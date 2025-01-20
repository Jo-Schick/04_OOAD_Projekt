package tasks;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class TaskController {
    private final Map<Integer, Task> tasks = new HashMap<Integer, Task>();

    public TaskController() {}

    public void addTask(Task task) {
        tasks.put(task.getId(), task);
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

    public void changeCategory(int id, Category category){
        tasks.get(id).setCategory(category);
    }

    public void changeDescription(int id, String description){
        tasks.get(id).setDescription(description);
    }
}
