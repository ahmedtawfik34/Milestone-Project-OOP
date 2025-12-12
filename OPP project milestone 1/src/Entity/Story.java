package Entity;

import java.util.ArrayList;
import java.util.List;


public class Story extends WorkItem {


    private List<Task> subTasks;


    public Story(String workItemId, String title, String description, String priority) {

        super(workItemId, title, description, priority);
        this.subTasks = new ArrayList<>(); // تهيئة قائمة المهام الفرعية
    }


    public void addTask(Task task) {
        this.subTasks.add(task);
    }

    public List<Task> getSubTasks() {
        return subTasks;
    }

    public void setSubTasks(List<Task> subTasks) {
        this.subTasks = subTasks;
    }
}
