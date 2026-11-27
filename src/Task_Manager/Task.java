package Task_Manager;

public class Task {
    private int taskId;
    private String title;
    private String description;
    private boolean isCompleted;

    Task(int taskId, String title, String description, boolean isCompleted){
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.isCompleted = isCompleted;
    }

//Getters

    public int getTaskId(){
        return taskId;
    }

    public String getTitle(){
        return title;
    }

    public String getDescription(){
        return description;
    }

    public boolean isCompleted(){
        return isCompleted;
    }

//Setters

    public void setTaskId(int taskId){
        this.taskId = taskId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCompleted(boolean completed) {
        this.isCompleted = completed;
    }
}
