package Entity;


public abstract class Developer extends Technical_Staff {


    public Developer(){}

    public Developer(String userId, String username, String password, String email, int nooftask,String position, int Mobile_number) {
        super(userId, username, password, email, nooftask, "Developer",Mobile_number);

    }

    public void Task() {
        System.out.println(getUsername() + " is working on  a task.");
    }
    @Override
    public void changed_tasks(){
        System.out.println(getUsername() + " changed task status to Ready for QA.");
    }

}