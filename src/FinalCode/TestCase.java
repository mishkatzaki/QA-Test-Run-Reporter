package FinalCode;

public abstract class TestCase implements Reportable {
//    . Abstract class TestCase implements Reportable:
//    private final id and duration; constructor;
//    final getId() and getDuration().
    private  final String id ;
    private final int duration;
public TestCase(String id,int duration){
    this.id=id;
this.duration=duration;


}
    public final String getId(){
        return id;
    }
    public int getDuration(){
    return duration;
    }

//    public abstract String  getType();
//    public abstract Boolean isPassed();

}
