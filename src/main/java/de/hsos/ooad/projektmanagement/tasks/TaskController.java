package de.hsos.ooad.projektmanagement.tasks;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class TaskController {
    private final Map<Integer, Task> tasks = new HashMap<Integer, Task>();
    private int counter = 0;

    public TaskController() {}

    public int addTask(String title, String description, Date deadline, Date createDate, Status status, User author) {
        counter++;
        tasks.put(counter, new Task(counter, title, description, deadline, createDate, status, author));
        return counter;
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

    public void changeDescription(int id, String description){
        tasks.get(id).setDescription(description);
    }

    public Task getTask(int id){
        return tasks.get(id);
    }

    public Map<Integer, Task> getTasks() {
        return tasks;
    }
}
