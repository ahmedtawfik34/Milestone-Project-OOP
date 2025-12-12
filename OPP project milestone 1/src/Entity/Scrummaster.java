package Entity;

public class Scrummaster extends USER {
    String Impediments;
    int No_of_Impediments;


    public Scrummaster(){}

    public Scrummaster(String userId, String username, String password, String email, String position, int Mobile_number, String impediments, int no_of_Impediments) {
        super(userId, username, password, email, position, Mobile_number);
        Impediments = impediments;
        No_of_Impediments = no_of_Impediments;
    }

    public String getImpediments() {
        return Impediments;
    }

    public void setImpediments(String impediments) {
        Impediments = impediments;
    }

    public int getNo_of_Impediments() {
        return No_of_Impediments;
    }

    public void setNo_of_Impediments(int no_of_Impediments) {
        No_of_Impediments = no_of_Impediments;
    }
}
