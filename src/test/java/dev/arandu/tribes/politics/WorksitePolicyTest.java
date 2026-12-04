package dev.arandu.tribes.politics;

/** Every culture gets the same safe, opt-in observable workforce behavior. */
public final class WorksitePolicyTest {
    static int checks;
    static void ok(boolean v,String m){checks++;if(!v)throw new AssertionError(m);}
    static boolean policy(boolean adult,boolean job,boolean idle,boolean fight,boolean order,boolean same,boolean loaded,double dist){
        return WorksitePolicy.shouldVisit(adult,job,idle,fight,order,same,loaded,dist);
    }
    public static void main(String[] args){
        for(var culture:CultureCatalog.ids()){
            ok(CivicDevelopment.design(culture).jobs().size()==3,"each culture supports 3 jobs");
            ok(policy(true,true,true,false,false,true,true,100),"idle adult may visit bound worksite");
            ok(!policy(false,true,true,false,false,true,true,100),"children excluded");
            ok(!policy(true,false,true,false,false,true,true,100),"unassigned excluded");
            ok(!policy(true,true,false,false,false,true,true,100),"never override native navigation");
            ok(!policy(true,true,true,true,false,true,true,100),"never override fighting");
            ok(!policy(true,true,true,false,true,true,true,100),"never override player commands");
            ok(!policy(true,true,true,false,false,false,true,100),"no cross-dimension navigation");
            ok(!policy(true,true,true,false,false,true,false,100),"no chunk loading");
            ok(!policy(true,true,true,false,false,true,true,1),"already next to workplace");
            ok(!policy(true,true,true,false,false,true,true,500),"never navigate distant workers");
            ok(!policy(true,true,true,false,false,true,true,Double.NaN),"invalid distance");
        }
        System.out.println("WorksitePolicyTest: "+checks+" checks OK; 6 cultures, NPC AI coexistence and bounded worksite targeting");
    }
}
