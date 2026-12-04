@echo off
cd /d "%~dp0"
set JAVA_HOME=C:\Users\victo\.jdks\temurin-17
if not exist "build\sim_gui.args" (
  call "%~dp0gradlew.bat" :writeSimArgs --max-workers=1
)
start "Tribes Living World Simulation" "C:\Users\victo\.jdks\temurin-17\bin\javaw.exe" @build/sim_gui.args -Dsim.scenario=river_bridge_caravan -Dsim.days=365 dev.arandu.tribes.simlab.SimulationWindowLauncher
