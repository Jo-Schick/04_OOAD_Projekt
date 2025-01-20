package tasks;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class TaskController {
    private final Map<Integer, Task> tasks = new HashMap<Integer, Task>();
    private int counter = 0;

    public TaskController() {}

    public void addTask(String title, String description, Date deadline, Date createDate, Status status, int categoryId, User author) {
        tasks.put(counter, new Task(counter, title, description, deadline, createDate, status, categoryId, author));
    }

    public void removeTask(int id){
        tasks.remove(id);
    }

    public void changeStatus(int id, Status status){
        tasks.get(id).setStatus(status);
    }

    public void changeDeadline(int id, Date deadline){
        tasks.get(id).setDeadline(deadline);
    }

    public void changeCategory(int taskId, int catId){
        tasks.get(taskId).setCategoryID(catId);
    }

    public void changeDescription(int id, String description){
        tasks.get(id).setDescription(description);
    }

    public Task getTask(int id){
        return tasks.get(id);
    }
}
