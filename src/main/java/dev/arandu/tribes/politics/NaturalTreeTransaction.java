package dev.arandu.tribes.politics;

import java.util.*;
import static dev.arandu.tribes.politics.NaturalTreeSnapshot.*;

/** Validate every observed block before committing an all-or-nothing removal. */
public final class NaturalTreeTransaction {
    public enum Status { COMMITTED, INCOMPLETE, CHANGED, REJECTED }
    public record Change(Pos position,Kind expected) {}
    public interface Target extends View {
        /** Must reject the whole batch without side effects if it cannot apply every change. */
        boolean removeAtomically(List<Change> changes);
    }
    private NaturalTreeTransaction() {}
    public static Status remove(Target target,Result tree) {
        if(!tree.complete()||tree.logs().isEmpty())return Status.INCOMPLETE;
        List<Change> changes=new ArrayList<>(tree.logs().size()+tree.leaves().size());
        for(Pos p:tree.logs())changes.add(new Change(p,Kind.LOG));
        for(Pos p:tree.leaves())changes.add(new Change(p,Kind.NATURAL_LEAF));
        changes.sort(Comparator.comparingInt((Change c)->c.position().y()).reversed()
            .thenComparingInt(c->c.position().x()).thenComparingInt(c->c.position().z()));
        for(Change change:changes)if(target.get(change.position())!=change.expected())return Status.CHANGED;
        return target.removeAtomically(List.copyOf(changes))?Status.COMMITTED:Status.REJECTED;
    }
}
