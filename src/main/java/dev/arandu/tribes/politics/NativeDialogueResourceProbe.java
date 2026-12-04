package dev.arandu.tribes.politics;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;

/** Read-only verifier against MCA Conversations 1.8.0 DialogueResourceIndex.
 * Confirms actual server-loaded resource visibility, NOT GUI menu routing.
 * Called manually, never in server tick; index rebuilding can be expensive. */
public final class NativeDialogueResourceProbe {
    private NativeDialogueResourceProbe(){}
    private static final String API="dev.otectus.mcaconversations.conversation.DialogueResourceIndex";
    public record Report(boolean apiAvailable,boolean indexLoaded,int questions,int answers,boolean fatal,List<String> missing){
        public Report {missing=List.copyOf(missing);}
    }
    public static Report inspect(Object resourceManager){
        if(resourceManager==null)return new Report(false,false,0,0,false,List.of("ResourceManager unavailable"));
        try {
            return inspect(resourceManager,Class.forName(API,false,NativeDialogueResourceProbe.class.getClassLoader()));
        }catch(ClassNotFoundException|SecurityException|LinkageError missing){
            return new Report(false,false,0,0,false,List.of("MCA Conversations not installed"));
        }
    }
    /** Testable with a stand-in exposing read(resourceManager), declares(name),
     * declaresAnswer(name,answer) and fatal(), matching the public 1.8.0 ABI. */
    public static Report inspect(Object resourceManager,Class<?> type){
        if(resourceManager==null||type==null)
            return new Report(false,false,0,0,false,List.of("ResourceManager/API missing"));
        try {
            Method read=null;
            for(Method method:type.getMethods())if(method.getName().equals("read")&&
                    Modifier.isStatic(method.getModifiers())&&method.getParameterCount()==1&&
                    method.getParameterTypes()[0].isInstance(resourceManager)){read=method;break;}
            if(read==null)return new Report(false,false,0,0,false,List.of("No compatible resource-index reader"));
            Object index=read.invoke(null,resourceManager);
            if(index==null)return new Report(true,false,0,0,false,List.of("Resource index absent"));
            Method declared=index.getClass().getMethod("declares",String.class);
            Method answer=index.getClass().getMethod("declaresAnswer",String.class,String.class);
            boolean fatal=Boolean.TRUE.equals(index.getClass().getMethod("fatal").invoke(index));
            int questions=0,answers=0;List<String> missing=new ArrayList<>();
            for(String culture:CultureCatalog.ids()){
                String shortName=culture.substring("tribesofmca:".length());
                String name="conversations.tribesofmca."+shortName;
                if(Boolean.TRUE.equals(declared.invoke(index,name)))questions++;
                else {missing.add(name);continue;}
                for(var topic:CulturalDialogueCatalog.nativePreviewTopics(culture)){
                    if(Boolean.TRUE.equals(answer.invoke(index,name,topic.id())))answers++;
                    else missing.add(name+"/"+topic.id());
                }
            }
            return new Report(true,true,questions,answers,fatal,missing);
        }catch(ReflectiveOperationException|LinkageError|SecurityException|IllegalArgumentException mismatch){
            return new Report(false,false,0,0,false,List.of("Incompatible MCA Conversations resource ABI"));
        }
    }
}
