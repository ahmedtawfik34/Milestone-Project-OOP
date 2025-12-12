package Entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class Sprint_Planning {

    private String sprintId;
    private String objective;
    private Date startDate;
    private Date endDate;
    private List<Technical_Staff> assignedTeam;
    private List<WorkItem> sprintBacklog;

    // الباني (Constructor)
    public Sprint_Planning(String sprintId, String objective, Date startDate, Date endDate) {
        this.sprintId = sprintId;
        this.objective = objective;
        this.startDate = startDate;
        this.endDate = endDate;
        this.assignedTeam = new ArrayList<>();
        this.sprintBacklog = new ArrayList<>();
    }



    public void addTeamMember(Technical_Staff member) {
        if (!assignedTeam.contains(member)) {
            this.assignedTeam.add(member);
            System.out.println(member.getUsername() + " added to Sprint " + sprintId);
        }
    }


    public void addWorkItem(WorkItem item) {
        this.sprintBacklog.add(item);
        System.out.println("WorkItem " + item.getTitle() + " added to Sprint " + sprintId);
    }


    public Date getEndDate() {
        return endDate;
    }
}