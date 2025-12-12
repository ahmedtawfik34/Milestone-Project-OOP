package Database; // نضعها في حزمة (package) منفصلة باسم database

import java.util.ArrayList;
import java.util.List;

// استيراد الكيانات التي قمنا ببنائها سابقاً
import Entity.USER;
import Entity.WorkItem;
import Entity.Sprint_Planning;

public class Project_Database {




    public static final List<USER> ALL_USERS = new ArrayList<>();


    public static final List<WorkItem> ALL_WORK_ITEMS = new ArrayList<>();

    public static final List<Sprint_Planning> ALL_SPRINTS = new ArrayList<>();



    public static void addUser(USER user) {
        ALL_USERS.add(user);
        System.out.println("User " + user.getUsername() + " added successfully.");
    }

    public static void addWorkItem(WorkItem item) {
        ALL_WORK_ITEMS.add(item);
        System.out.println("WorkItem " + item.getTitle() + " added successfully.");
    }




    public static USER findUserByUsername(String username) {
        for (USER user : ALL_USERS) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }


}