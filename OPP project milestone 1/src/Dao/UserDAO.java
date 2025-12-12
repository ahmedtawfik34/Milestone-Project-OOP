package Dao; // حزمة (package) جديدة لطبقة DAO

import Database.Project_Database;
import Entity.USER;

import java.util.List;


public class UserDAO {

    // 1. عملية (Create - إنشاء): إضافة مستخدم جديد
    public boolean saveUser(USER user) {
        // التحقق من أن المستخدم غير موجود بالفعل
        if (Project_Database.findUserByUsername(user.getUsername()) != null) {
            System.out.println("Error: User with this username already exists.");
            return false;
        }

        // استخدام دالة الإضافة من فئة التخزين (Database)
        Project_Database.addUser(user);
        return true;
    }

    // 2. عملية (Retrieve - قراءة): الحصول على مستخدم
    public USER getUserByUsername(String username) {
        // استخدام دالة البحث من فئة التخزين (Database)
        return Project_Database.findUserByUsername(username);
    }

    // 3. عملية (Retrieve - قراءة): الحصول على جميع المستخدمين
    public List<USER> getAllUsers() {
        // يتم إرجاع القائمة الثابتة بالكامل
        return Project_Database.ALL_USERS;
    }

    // 4. عمليات التحديث والحذف (Update/Delete)

    // مثال: تحديث كلمة المرور
    public boolean updatePassword(String username, String newPassword) {
        USER user = getUserByUsername(username);
        if (user != null) {
            // هنا يجب استخدام setPassword() داخل فئة User (للتغليف)
            // user.setPassword(newPassword);
            System.out.println("Password updated for user: " + username);
            return true;
        }
        return false;
    }

    // ... (إضافة دوال DAO لكل عملية مطلوبة على المستخدمين) ...
}