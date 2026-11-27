package Inheratance;

public class AutomationTask extends Task{
    public int extraMinutes;

    public AutomationTask(String id, int plannedMinutes, int extraMinutes) {
        super(id, plannedMinutes);
        this.extraMinutes = extraMinutes;
    }
    public void details(){
        super.label();
        if(extraMinutes<0 || extraMinutes>100){
            throw new RuntimeException();
        }else
        System.out.print(" | minutes= " );
        System.out.println(super.getPlannedMinutes() + extraMinutes );
    }
}
