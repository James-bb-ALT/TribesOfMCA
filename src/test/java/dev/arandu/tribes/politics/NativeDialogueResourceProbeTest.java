package dev.arandu.tribes.politics;

import java.util.*;
public final class NativeDialogueResourceProbeTest {
    static int checks;
    static void ok(boolean valid,String note){checks++;if(!valid)throw new AssertionError(note);}
    public static final class Manager { }
    public static final class Index {
        final boolean complete;
        Index(boolean complete){this.complete=complete;}
        public boolean declares(String name){return complete&&name.startsWith("conversations.tribesofmca.");}
        public boolean declaresAnswer(String question,String answer){return declares(question)&&!answer.isBlank();}
        public boolean fatal(){return false;}
    }
    public static final class AvailableApi {
        public static Index read(Manager m){return new Index(true);}
    }
    public static final class EmptyApi {
        public static Index read(Manager m){return new Index(false);}
    }
    public static final class WrongApi {
        public static Object read(String unsupported){throw new AssertionError("Should not invoke mismatched method");}
    }
    public static void main(String[] args){
        var r=NativeDialogueResourceProbe.inspect(new Manager(),AvailableApi.class);
        ok(r.apiAvailable()&&r.indexLoaded(),"server index reached via public API");
        ok(r.questions()==6,"six native culture questions loaded");
        ok(r.answers()==18,"eighteen culture answer keys loaded");
        ok(!r.fatal()&&r.missing().isEmpty(),"no missing preview resources");
        var incomplete=NativeDialogueResourceProbe.inspect(new Manager(),EmptyApi.class);
        ok(incomplete.questions()==0&&incomplete.answers()==0&&incomplete.missing().size()==6,"missing questions reported, not invented");
        ok(!NativeDialogueResourceProbe.inspect(new Manager(),WrongApi.class).indexLoaded(),"wrong signatures refused");
        ok(!NativeDialogueResourceProbe.inspect(null,AvailableApi.class).apiAvailable(),"no resource manager handled");
        for(String culture:CultureCatalog.ids())ok(CulturalDialogueCatalog.nativePreviewTopics(culture).size()==3,"three topics for "+culture);
        System.out.println("NativeDialogueResourceProbeTest: "+checks+" checks OK; 6 native questions, 18 answer keys, negative cases");
    }
}
