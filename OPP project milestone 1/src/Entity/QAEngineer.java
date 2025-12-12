package Entity;


public abstract class QAEngineer extends Technical_Staff {



    public QAEngineer(String userId, String username, String password, String email, int nooftask, String position, int Mobile_number) {
        super(userId, username, password, email, nooftask, position, Mobile_number);
    }


    public void testTask(String taskId) {
        System.out.println(getUsername() + " is running tests for task: " + taskId);
    }

    @Override
    public void updateTaskStatus() {
        System.out.println(getUsername() + " changed task status to either Accepted or Rejected.");

    }
}