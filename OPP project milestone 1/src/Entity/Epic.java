package Entity;

import java.util.ArrayList;
import java.util.List;

public class Epic extends WorkItem {

    private List<Story> stories;

    public Epic(String workItemId, String title, String description, String priority) {

        super(workItemId, title, description, priority);
        this.stories = new ArrayList<>();
    }

    public void addStory(Story story) {
        this.stories.add(story);
    }




}