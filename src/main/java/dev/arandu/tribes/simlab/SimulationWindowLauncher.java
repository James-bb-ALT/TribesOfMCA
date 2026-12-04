package dev.arandu.tribes.simlab;

import dev.arandu.tribes.cartography.CartographerManager;
import dev.arandu.tribes.chronicle.ChronicleEntry;
import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.infrastructure.CulturalBridgePlanner;
import dev.arandu.tribes.infrastructure.ResourceReserveManager;
import dev.arandu.tribes.infrastructure.RoadDevelopmentPlanner;
import dev.arandu.tribes.landtravel.CaravanRecord;
import dev.arandu.tribes.landtravel.transport.TransportCapabilityRegistry;
import dev.arandu.tribes.living.SettlementDevelopmentPlanner;
import dev.arandu.tribes.living.SettlementEnums;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementWorkOrder;
import dev.arandu.tribes.livingworld.LivingWorldCoordinator;
import dev.arandu.tribes.livingworld.LivingWorldSimExtension;
import dev.arandu.tribes.migration.MigrationRecord;
import net.minecraft.core.BlockPos;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.util.*;
import java.util.List;

/**
 * Interactive real-time Desktop Visualizer for Tribes Living World Simulation Lab.
 * Runs the real domain SimulationEngine + LivingWorldCoordinator tick-by-tick visibly on screen.
 */
public final class SimulationWindowLauncher extends JFrame {
    private static final Color BG_DARK = new Color(15, 19, 26);
    private static final Color PANEL_DARK = new Color(24, 30, 40);
    private static final Color BORDER_DARK = new Color(46, 56, 72);
    private static final Color TEXT_LIGHT = new Color(230, 237, 243);
    private static final Color TEXT_MUTED = new Color(148, 163, 184);

    private final JComboBox<String> scenarioBox;
    private final JButton playPauseBtn;
    private final JButton resetBtn;
    private final JSlider speedSlider;
    private final JLabel statusLabel;
    private final WorldMapPanel mapPanel;
    private final JTextArea kpiArea;
    private final JTextArea chronicleArea;
    private final ChartPanel chartPanel;

    private SimulationScenarioCatalog.ScenarioConfig config;
    private SimulationClock clock;
    private SimWorldSpi.HeadlessWorld world;
    private LivingWorldSimExtension ext;
    private boolean running = true;
    private int currentDay = 0;
    private int fatalViolations = 0;
    private final List<Integer> popHistory = new ArrayList<>();
    private final List<Integer> foodHistory = new ArrayList<>();
    private final List<String> liveEvents = new ArrayList<>();
    private javax.swing.Timer stepTimer;

    public SimulationWindowLauncher(String initialScenario, long seed, int days) {
        super("Tribes Living World — Simulacao Ao Vivo");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1440, 880);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout(8, 8));

        // Top controls
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        topBar.setBackground(PANEL_DARK);
        topBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_DARK));

        JLabel titleLbl = new JLabel("TRIBES LIVING WORLD SIM");
        titleLbl.setForeground(new Color(96, 165, 250));
        titleLbl.setFont(new Font("SansSerif", Font.BOLD, 15));
        topBar.add(titleLbl);

        String[] scenarios = {
            "river_bridge_caravan", "peaceful_growth", "mass_migration",
            "collapse_and_recovery", "maritime_world", "regional_trade",
            "hostile_frontier", "resource_scarcity", "optional_dependencies",
            "long_term_civilization"
        };
        scenarioBox = new JComboBox<>(scenarios);
        scenarioBox.setSelectedItem(initialScenario);
        topBar.add(styledLabel("Cenario:"));
        topBar.add(scenarioBox);

        playPauseBtn = new JButton("Pausar");
        resetBtn = new JButton("Reiniciar");
        JButton stepBtn = new JButton("+1 Dia");
        speedSlider = new JSlider(1, 20, 6);
        speedSlider.setBackground(PANEL_DARK);
        speedSlider.setPreferredSize(new Dimension(130, 24));

        topBar.add(playPauseBtn);
        topBar.add(stepBtn);
        topBar.add(resetBtn);
        topBar.add(styledLabel("Velocidade:"));
        topBar.add(speedSlider);

        statusLabel = new JLabel("Dia 0 | Inicializando...");
        statusLabel.setForeground(new Color(74, 222, 128));
        statusLabel.setFont(new Font("Monospaced", Font.BOLD, 13));
        topBar.add(statusLabel);
        add(topBar, BorderLayout.NORTH);

        // Map canvas (center)
        mapPanel = new WorldMapPanel();
        add(mapPanel, BorderLayout.CENTER);

        // Right sidebar
        JPanel rightPanel = new JPanel(new BorderLayout(8, 8));
        rightPanel.setPreferredSize(new Dimension(430, 0));
        rightPanel.setBackground(BG_DARK);
        rightPanel.setBorder(new EmptyBorder(6, 0, 6, 8));

        kpiArea = new JTextArea(11, 36);
        kpiArea.setEditable(false);
        kpiArea.setBackground(PANEL_DARK);
        kpiArea.setForeground(TEXT_LIGHT);
        kpiArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        kpiArea.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(BORDER_DARK), "Telemetria em Tempo Real", 0, 0,
            new Font("SansSerif", Font.BOLD, 12), new Color(147, 197, 253)
        ));

        chartPanel = new ChartPanel();
        chartPanel.setPreferredSize(new Dimension(410, 150));

        chronicleArea = new JTextArea();
        chronicleArea.setEditable(false);
        chronicleArea.setLineWrap(true);
        chronicleArea.setWrapStyleWord(true);
        chronicleArea.setBackground(PANEL_DARK);
        chronicleArea.setForeground(new Color(226, 232, 240));
        chronicleArea.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JScrollPane chronScroll = new JScrollPane(chronicleArea);
        chronScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(BORDER_DARK), "World Chronicle & Global Event Bus", 0, 0,
            new Font("SansSerif", Font.BOLD, 12), new Color(252, 211, 77)
        ));

        JPanel topRight = new JPanel(new BorderLayout(6, 6));
        topRight.setBackground(BG_DARK);
        topRight.add(kpiArea, BorderLayout.NORTH);
        topRight.add(chartPanel, BorderLayout.CENTER);

        rightPanel.add(topRight, BorderLayout.NORTH);
        rightPanel.add(chronScroll, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);

        // Wire controls
        playPauseBtn.addActionListener(e -> {
            running = !running;
            playPauseBtn.setText(running ? "Pausar" : "Retomar");
        });
        resetBtn.addActionListener(e -> initScenario((String) scenarioBox.getSelectedItem(), seed, days));
        scenarioBox.addActionListener(e -> initScenario((String) scenarioBox.getSelectedItem(), seed, days));
        stepBtn.addActionListener(e -> {
            advanceSimulationSubstep();
            refreshUi();
        });

        initScenario(initialScenario, seed, days);

        stepTimer = new javax.swing.Timer(120, e -> {
            if (!running) return;
            int ticks = Math.max(1, speedSlider.getValue() / 4);
            for (int i = 0; i < ticks; i++) {
                if (currentDay >= config.days()) {
                    running = false;
                    playPauseBtn.setText("Concluido (Reiniciar)");
                    break;
                }
                advanceSimulationSubstep();
            }
            refreshUi();
        });
        stepTimer.start();
    }

    private static JLabel styledLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(TEXT_LIGHT);
        return l;
    }

    private void initScenario(String scenarioId, long seed, int daysOverride) {
        int days = daysOverride > 0 ? daysOverride : ("long_term_civilization".equals(scenarioId) ? 1000 : 365);
        int sets = switch (scenarioId) {
            case "river_bridge_caravan" -> 6;
            case "long_term_civilization" -> 25;
            default -> 10;
        };
        config = SimulationScenarioCatalog.resolve(scenarioId, seed, days, sets, SimWorldSpi.OptionalModProfile.full());
        clock = new SimulationClock(0L);
        world = SimulationScenarioCatalog.bootstrapWorld(config);
        ext = new LivingWorldSimExtension();
        ext.chronicle.attachToEventBus(world.eventBus());
        TransportCapabilityRegistry.setTestOverrideProfile(config.optionalMods());

        currentDay = 0;
        fatalViolations = 0;
        popHistory.clear();
        foodHistory.clear();
        liveEvents.clear();
        world.eventBus().subscribe("gui_feed", GlobalEventBus.SubscriberMode.CONFIRMED_ONLY, ev -> true, ev -> {
            String line = String.format("[Dia %d] %s (%s)%s",
                clock.simulatedDay() + 1, ev.eventType.name(),
                ev.settlementId != null ? ev.settlementId : "mundo",
                ev.payload.isEmpty() ? "" : " -> " + ev.payload);
            liveEvents.add(line);
            if (liveEvents.size() > 80) liveEvents.remove(0);
        });
        running = true;
        playPauseBtn.setText("Pausar");
        refreshUi();
    }

    private void advanceSimulationSubstep() {
        currentDay++;
        for (int phase = 0; phase < 4; phase++) {
            clock.advanceTicks(SimulationClock.TICKS_PER_DAY / 4L);
            long nowTick = clock.nowTick();
            for (SettlementRecord s : world.all()) {
                SettlementDevelopmentPlanner.simulateStrategicLod2Step(
                    s, world.workOrders(), world.requests(), world.all(), nowTick
                );
                world.requests().processSettlementRequests(s, world.workOrders(), world.all(), nowTick);
                for (SettlementWorkOrder wo : world.workOrders().activeForSettlement(s.settlementId)) {
                    wo.completedSteps = Math.min(Math.max(1, wo.totalSteps), wo.completedSteps + 4);
                    if (wo.completedSteps >= Math.max(1, wo.totalSteps)) {
                        SettlementDevelopmentPlanner.completeOrderInModel(s, wo, nowTick);
                        dev.arandu.tribes.events.LivingEventPublishers.publishOrderCompleted(
                            world.eventBus(), s, wo.type, wo.orderId, wo.location, nowTick
                        );
                    }
                }
                if (phase == 0 && !s.ruinState) {
                    world.addStock(s.settlementId, "minecraft:bread", Math.max(2, s.cropsCount / (config.scarcityBias() ? 3 : 2)));
                    world.addStock(s.settlementId, "minecraft:oak_planks", config.scarcityBias() ? 1 : 4);
                    world.consumeStock(s.settlementId, "minecraft:bread", Math.max(1, s.population / 5));
                }
                s.lastSimulatedTick = nowTick;
            }
            LivingWorldCoordinator.stepWorldSystems(
                world, world, world, ext.chronicle,
                ext.caravans, ext.travelers, ext.cartographers,
                ext.roads, ext.bridges, ext.reserves, ext.migrations, ext.ruins,
                6000L, nowTick, config.crisisCollapseMode()
            );
            world.eventBus().drainUpTo(256);
        }
        world.workOrders().pruneCompletedOlderThan(clock.nowTick(), 48000L);
        world.requests().pruneTerminalOlderThan(clock.nowTick(), 48000L);

        if (currentDay % 5 == 0 || currentDay == 1) {
            fatalViolations += SimulationReportWriter.countFatalOrError(InvariantChecker.checkWorld(world, clock.nowTick(), false));
        }

        int totalPop = 0, totalFood = 0;
        for (SettlementRecord s : world.all()) {
            totalPop += s.population;
            totalFood += world.getStock(s.settlementId, "minecraft:bread");
        }
        popHistory.add(totalPop);
        foodHistory.add(totalFood);
    }

    private void refreshUi() {
        int active = 0, ruined = 0, pop = 0, guards = 0, structs = 0, food = 0, wood = 0;
        for (SettlementRecord s : world.all()) {
            if (s.ruinState) ruined++; else active++;
            pop += s.population;
            guards += s.knownGuardsCount;
            structs += s.structures.all().size();
            food += world.getStock(s.settlementId, "minecraft:bread");
            wood += world.getStock(s.settlementId, "minecraft:oak_planks") + world.getStock(s.settlementId, "minecraft:oak_log");
        }
        var m = world.eventBus().metrics();
        statusLabel.setText(String.format("Dia %d/%d | Tick %,d | Invariantes(F/E)=%d",
            currentDay, config.days(), clock.nowTick(), fatalViolations));

        kpiArea.setText(String.format(
            "Assentamentos : %d ativos / %d ruinas%n"
                + "Populacao     : %d civis / %d guardas%n"
                + "Estruturas    : %d construcoes%n"
                + "Estoques      : %d comida | %d madeira%n"
                + "Caravanas     : %d ativas | %d concluidas (%d cargas)%n"
                + "Estradas      : %d corredores mapeados%n"
                + "Pontes        : %d abertas / %d planejadas%n"
                + "Migracoes     : %d integradas | Reservas: %d%n"
                + "Event Bus     : %d publicados / %d despachados",
            active, ruined, pop, guards, structs, food, wood,
            ext.caravans.activeCount(), ext.caravans.completedTripsCount(), ext.caravans.totalTradeUnitsMoved(),
            ext.roads.allRoads().size(), ext.bridges.openBridgesCount(), ext.bridges.allBridges().size(),
            ext.migrations.completedMigrationsCount(), ext.reserves.allReserves().size(),
            m.publishedCount(), m.dispatchedCount()
        ));

        StringBuilder sb = new StringBuilder();
        List<ChronicleEntry> cList = ext.chronicle.allEntries();
        int from = Math.max(0, liveEvents.size() - 25);
        for (int i = liveEvents.size() - 1; i >= from; i--) {
            sb.append(liveEvents.get(i)).append('\n');
        }
        if (!cList.isEmpty()) {
            sb.append("\n--- Ultimas Cronicas (" + cList.size() + ") ---\n");
            for (int i = cList.size() - 1; i >= Math.max(0, cList.size() - 6); i--) {
                var ce = cList.get(i);
                sb.append("[").append(ce.formattedDate()).append("] ").append(ce.headline).append('\n');
            }
        }
        chronicleArea.setText(sb.toString());
        chronicleArea.setCaretPosition(0);
        mapPanel.repaint();
        chartPanel.repaint();
    }

    private final class WorldMapPanel extends JPanel {
        WorldMapPanel() {
            setBackground(new Color(17, 24, 34));
            setBorder(BorderFactory.createLineBorder(BORDER_DARK));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (world == null) return;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            int minX = -320, maxX = 320, minZ = -320, maxZ = 320;
            for (SettlementRecord s : world.all()) {
                minX = Math.min(minX, s.centerPos.getX() - 90);
                maxX = Math.max(maxX, s.centerPos.getX() + 90);
                minZ = Math.min(minZ, s.centerPos.getZ() - 90);
                maxZ = Math.max(maxZ, s.centerPos.getZ() + 90);
            }
            double scaleX = (w - 80.0) / Math.max(1, maxX - minX);
            double scaleZ = (h - 80.0) / Math.max(1, maxZ - minZ);
            double scale = Math.min(scaleX, scaleZ);
            double offX = (w - (maxX - minX) * scale) / 2.0 - minX * scale;
            double offZ = (h - (maxZ - minZ) * scale) / 2.0 - minZ * scale;

            // Terrain water / forest backdrop grid
            int step = 24;
            for (int gx = minX; gx <= maxX; gx += step) {
                for (int gz = minZ; gz <= maxZ; gz += step) {
                    int sx = (int) (gx * scale + offX);
                    int sz = (int) (gz * scale + offZ);
                    int cellW = Math.max(4, (int) Math.ceil(step * scale) + 1);
                    if (world.isWaterAt(gx, gz)) {
                        g2.setColor(new Color(26, 78, 128, 180));
                        g2.fillRect(sx, sz, cellW, cellW);
                    } else if ("forest".equals(world.biomeCategoryAt(gx, gz))) {
                        g2.setColor(new Color(22, 54, 38, 110));
                        g2.fillRect(sx, sz, cellW, cellW);
                    }
                }
            }

            // Roads connecting pairs
            for (RoadDevelopmentPlanner.RoadCorridorState road : ext.roads.allRoads()) {
                SettlementRecord a = world.get(road.settlementA);
                SettlementRecord b = world.get(road.settlementB);
                if (a == null || b == null) continue;
                int x1 = (int) (a.centerPos.getX() * scale + offX);
                int y1 = (int) (a.centerPos.getZ() * scale + offZ);
                int x2 = (int) (b.centerPos.getX() * scale + offX);
                int y2 = (int) (b.centerPos.getZ() * scale + offZ);
                Color roadCol = switch (road.stage) {
                    case BUILT_ROAD -> new Color(250, 204, 21);
                    case CONSOLIDATED_ROAD -> new Color(217, 119, 6);
                    case TRODDEN_PATH -> new Color(161, 98, 7);
                    default -> new Color(100, 116, 139);
                };
                g2.setColor(roadCol);
                g2.setStroke(new BasicStroke(road.stage.tier + 1.5f));
                g2.draw(new Line2D.Double(x1, y1, x2, y2));
            }

            // Reserves
            for (ResourceReserveManager.ResourceReserve res : ext.reserves.allReserves()) {
                int rx = (int) (res.centerPos.getX() * scale + offX);
                int ry = (int) (res.centerPos.getZ() * scale + offZ);
                g2.setColor(res.kind == ResourceReserveManager.ReserveKind.FORESTRY_AREA
                    ? new Color(34, 197, 94, 170) : new Color(148, 163, 184, 170));
                g2.fillRect(rx - 3, ry - 3, 6, 6);
            }

            // Cultural Bridges
            for (CulturalBridgePlanner.BridgeProject br : ext.bridges.allBridges()) {
                int bx = (int) (br.centerPos.getX() * scale + offX);
                int by = (int) (br.centerPos.getZ() * scale + offZ);
                g2.setColor(br.state == CulturalBridgePlanner.BridgeState.OPEN_FOR_CARTS
                    ? new Color(56, 189, 248) : new Color(251, 146, 60));
                g2.fillRect(bx - 12, by - 5, 24, 10);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 10));
                g2.drawString("PONTE (" + br.profile.cultureId + " " + br.completedModules + "/" + br.totalModules + ")", bx - 30, by - 8);
            }

            // Active Caravans
            for (CaravanRecord cr : ext.caravans.all()) {
                if (cr.isTerminal()) continue;
                int cx = (int) (cr.currentPos.getX() * scale + offX);
                int cy = (int) (cr.currentPos.getZ() * scale + offZ);
                g2.setColor(new Color(250, 204, 21));
                g2.fillRect(cx - 5, cy - 5, 10, 10);
                g2.setColor(Color.BLACK);
                g2.drawRect(cx - 5, cy - 5, 10, 10);
                g2.setColor(new Color(254, 240, 138));
                g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
                g2.drawString("Caravana", cx + 7, cy + 4);
            }

            // Cartographers
            for (CartographerManager.CartographerMission cm : ext.cartographers.allMissions()) {
                if (cm.completed) continue;
                int mx = (int) (cm.currentPos.getX() * scale + offX);
                int my = (int) (cm.currentPos.getZ() * scale + offZ);
                g2.setColor(new Color(192, 132, 252));
                g2.fill(new Ellipse2D.Double(mx - 4, my - 4, 8, 8));
                g2.drawString("Cartografo", mx + 6, my + 3);
            }

            // Migrations
            for (MigrationRecord mr : ext.migrations.all()) {
                if (mr.isTerminal()) continue;
                int mx = (int) ((mr.currentPos.getX() + (mr.destinationPos.getX() - mr.currentPos.getX()) * mr.progressFraction) * scale + offX);
                int my = (int) ((mr.currentPos.getZ() + (mr.destinationPos.getZ() - mr.currentPos.getZ()) * mr.progressFraction) * scale + offZ);
                g2.setColor(new Color(52, 211, 153));
                g2.fill(new Ellipse2D.Double(mx - 4, my - 4, 8, 8));
            }

            // Settlements
            for (SettlementRecord s : world.all()) {
                int sx = (int) (s.centerPos.getX() * scale + offX);
                int sy = (int) (s.centerPos.getZ() * scale + offZ);
                int r = Math.max(9, Math.min(26, 7 + s.population / 4));
                Color civCol = switch (s.civilizationId.toLowerCase(Locale.ROOT)) {
                    case "guarani" -> new Color(34, 197, 94);
                    case "haudenosaunee" -> new Color(239, 68, 68);
                    case "hausa" -> new Color(245, 158, 11);
                    case "maya" -> new Color(20, 184, 166);
                    case "nordic" -> new Color(59, 130, 246);
                    default -> new Color(168, 85, 247);
                };
                if (s.ruinState) civCol = new Color(107, 114, 128);
                g2.setColor(new Color(civCol.getRed(), civCol.getGreen(), civCol.getBlue(), 65));
                g2.fill(new Ellipse2D.Double(sx - r * 1.6, sy - r * 1.6, r * 3.2, r * 3.2));
                g2.setColor(civCol);
                g2.fill(new Ellipse2D.Double(sx - r, sy - r, r * 2.0, r * 2.0));
                g2.setColor(Color.WHITE);
                g2.draw(new Ellipse2D.Double(sx - r, sy - r, r * 2.0, r * 2.0));
                g2.setFont(new Font("SansSerif", Font.BOLD, 11));
                String lbl = s.civilizationId.toUpperCase(Locale.ROOT) + " (" + s.population + (s.ruinState ? " RUINA)" : ")");
                g2.drawString(lbl, sx - 28, sy + r + 13);
            }

            // Legend bar at bottom-left
            g2.setColor(new Color(15, 23, 42, 210));
            g2.fillRoundRect(10, h - 38, 680, 28, 8, 8);
            g2.setColor(TEXT_LIGHT);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2.drawString("Legenda: Circulos=Vilas | Amarelo=Caravana/Estrada | Azul=Rio/Ponte Cultural | Roxo=Cartografo | Verde=Migracao", 20, h - 20);
            g2.dispose();
        }
    }

    private final class ChartPanel extends JPanel {
        ChartPanel() {
            setBackground(PANEL_DARK);
            setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(BORDER_DARK), "Populacao (Verde) & Alimento (Laranja)", 0, 0,
                new Font("SansSerif", Font.BOLD, 12), new Color(134, 239, 172)
            ));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (popHistory.size() < 2) return;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth() - 24, h = getHeight() - 34;
            drawSeries(g2, popHistory, new Color(74, 222, 128), w, h);
            drawSeries(g2, foodHistory, new Color(251, 146, 60), w, h);
            g2.dispose();
        }

        private void drawSeries(Graphics2D g2, List<Integer> data, Color col, int w, int h) {
            int max = 1;
            for (int v : data) max = Math.max(max, v);
            g2.setColor(col);
            g2.setStroke(new BasicStroke(2f));
            for (int i = 1; i < data.size(); i++) {
                int x1 = 12 + (int) (((i - 1) / (double) Math.max(1, data.size() - 1)) * w);
                int x2 = 12 + (int) ((i / (double) Math.max(1, data.size() - 1)) * w);
                int y1 = 22 + h - (int) ((data.get(i - 1) / (double) max) * (h - 6));
                int y2 = 22 + h - (int) ((data.get(i) / (double) max) * (h - 6));
                g2.drawLine(x1, y1, x2, y2);
            }
        }
    }

    public static void main(String[] args) {
        String scenario = System.getProperty("sim.scenario", "river_bridge_caravan");
        long seed = Long.getLong("sim.seed", 202615L);
        int days = Integer.getInteger("sim.days", 365);
        SwingUtilities.invokeLater(() -> {
            try {
                SimulationWindowLauncher frame = new SimulationWindowLauncher(scenario, seed, days);
                frame.setVisible(true);
                frame.setExtendedState(JFrame.NORMAL);
                frame.setAlwaysOnTop(true);
                frame.toFront();
                frame.requestFocus();
                frame.setAlwaysOnTop(false);
                System.out.println("GUI_WINDOW_VISIBLE=" + frame.isVisible() + " showing=" + frame.isShowing());
            } catch (Throwable t) {
                t.printStackTrace();
            }
        });
    }
}
