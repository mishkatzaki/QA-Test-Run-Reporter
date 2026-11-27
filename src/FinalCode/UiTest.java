package FinalCode;

public class UiTest extends TestCase{
 private int visibility;
    public UiTest (String id,int duration,int visibility){
        super(id,duration);
      this.visibility=visibility;
    }


//    public  int getDuriation(int duration){
//        return duration;
//    };

//
//    public String getId() {
//        return "";
//    }

    public  String  getType(){
return "UI";
    };
    public  boolean isPassed(){


            return Reportable.withinTimeLimit(getDuration())
                    && visibility ==1;
        }

    };


