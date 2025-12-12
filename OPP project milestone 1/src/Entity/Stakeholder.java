package Entity;


public class Stakeholder extends USER {


    public Stakeholder(String userId, String username, String password, String email,String position,int Mobile_number) {

        super(userId, username, password, email, "STAKEHOLDER",Mobile_number);
    }


    public void viewRequests() {
        System.out.println(getUsername() + " is viewing high-level requests across projects.");
        // هنا يمكن إضافة منطق لاسترجاع قائمة من الـ Epics/Stories
    }


    public void createHighLevelRequest(String requestTitle) {
        System.out.println(getUsername() + " created a new high-level request: " + requestTitle);

    }

    public Stakeholder() {
    }

}