package Entity;


public abstract class Technical_Staff extends USER {
    private int nooftask ;
    private int currentTaskCount;
    private String Taskname;
    public Technical_Staff(String userId, String username, String password, String email, int nooftask, String position,int Mobile_number) {

        super(userId, username, password, email, "TECHNICAL_STAFF",Mobile_number);
        this.nooftask = this.nooftask;
        this.currentTaskCount = 0; // يبدأ بصفر

    }
    public Technical_Staff(){}

    public void viewAssignedTasks() {
        System.out.println(getUsername() + " number of tasks is"+getNooftask());
    }

    // Getters and Setters for capacity and currentTaskCount
    public int getNooftask() {
        return nooftask;
    }

    public void setNooftask(int nooftask) {
        this.nooftask = nooftask;
    }

    public int getCurrentTaskCount() {
        return currentTaskCount;
    }

    public void setCurrentTaskCount(int currentTaskCount) {
        this.currentTaskCount = currentTaskCount;
    }

    public String getTaskname() {
        return Taskname;
    }

    public void setTaskname(String taskname) {
        Taskname = taskname;
    }

    public abstract void changed_tasks();


    public abstract void updateTaskStatus();

}