package FinalCode;

public  class ApiTest extends TestCase{
 private int status;

public ApiTest (String id, int duration,int status){
    super(id,duration);
    this.status=status;
}
//    override getType() and isPassed().


//    public String getId() {
//        return "";
//    }

    public  String  getType(){
 return "API";
    };
    public boolean   isPassed() {

        return Reportable.withinTimeLimit(getDuration())
                && status >= 200
                && status <= 299;
    }







}
