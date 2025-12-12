package Entity;

public class USER {

    private String userId;
    private String username;
    private String password; // يجب التعامل معها بعناية في تطبيق حقيقي
    private String email;
    private String position; // لتسهيل تحديد الدور عند تسجيل الدخول
    private int Mobile_number;

    public USER(String userId, String username, String password, String email, String position,int Mobile_number) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.position= position;
        this.Mobile_number=Mobile_number;
    }

    public USER() {
    }



    public String getUsername() {
        return username;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getMobile_number() {
        return Mobile_number;
    }

    public void setMobile_number(int mobile_number) {
        Mobile_number = mobile_number;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String viewProfile() {
        return "Username: " + username + ", Position " + position;
    }
}