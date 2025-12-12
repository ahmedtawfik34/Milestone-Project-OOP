package Entity;


public class WorkItem {


    private String workItemId;
    private String title;
    private String description;
    private String status; // مثال: To Do, In Progress, Done, Blocked
    private String priority;

    private Technical_Staff assignedTo;



    public WorkItem(String workItemId, String title, String description, String priority,String status) {
        this.workItemId = workItemId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;

    }

    public WorkItem(String workItemId, String title, String description, String priority) {
    }



    public void setWorkItemId(String workItemId) {
        this.workItemId = workItemId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }


    public String getWorkItemId() {
        return workItemId;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {

        this.status = status;
    }
    public void setAssignedTo(Technical_Staff staff) {
        this.assignedTo = staff;
    }

}