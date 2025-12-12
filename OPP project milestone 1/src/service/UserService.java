package service;

import Dao.UserDAO;
import Entity.USER;
import Entity.Technical_Staff;
import Entity.Stakeholder;

public class UserService {


    private UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }


    public USER registerUser(String username, String password, String email, String position) {
        // التحقق من منطق العمل (Business Logic): هل المستخدم موجود بالفعل؟
        if (userDAO.getUserByUsername(username) != null) {
            System.err.println("Registration Failed: Username already taken.");
            return null;
        }

        // إنشاء الكائن بناءً على الدور (تطبيق قاعدة الـ Factory Pattern ضمنيًا)
        USER newUser = null;
        String newUserId = "U" + (userDAO.getAllUsers().size() + 1); // إنشاء ID بسيط


        // ... (إضافة بقية الأدوار: QA, ScrumMaster) ...

        if (newUser != null) {
            userDAO.saveUser(newUser); // حفظ المستخدم عبر الـ DAO
            return newUser;
        }

        System.err.println("Registration Failed: Invalid role specified.");
        return null;
    }

    // 2. وظيفة تسجيل الدخول (Login)
    /**
     * التحقق من بيانات المستخدم لتسجيل الدخول
     * @param username
     * @param password
     * @return كائن المستخدم (User) في حالة النجاح، أو null في حالة الفشل
     */
    public USER login(String username, String password) {
        USER user = userDAO.getUserByUsername(username);

        // 1. التحقق من الوجود (Business Logic)
        if (user == null) {
            System.err.println("Login Failed: User not found.");
            return null;
        }

        
        if (user.getPassword().equals(password)) {
            System.out.println("Login Successful for: " + username);
            return user;
        } else {
            System.err.println("Login Failed: Incorrect password.");
            return null;
        }
    }
}