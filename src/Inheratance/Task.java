package Inheratance;

public class Task {
    private String id;
    private int plannedMinutes;

    public Task(String id, int plannedMinutes) {
        this.id = id;
        this.plannedMinutes = plannedMinutes;
    }
    public int getPlannedMinutes(){
        return plannedMinutes;
    }
    public void label(){
        if(plannedMinutes<0 || plannedMinutes>500){
            throw new RuntimeException();
        }else
        System.out.print("Task " + id);
    }
}
