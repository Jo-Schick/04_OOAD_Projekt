package de.hsos.ooad.projektmanagement.tasks;

import java.util.*;

public class TaskController implements Controller<Task> {
    private final Map<Integer, Task> tasks = new HashMap<Integer, Task>();
    private int counter = 0;

    public TaskController() {}

    public int getCounter() {
        return counter;
    }

    public void add(Task task) {
        tasks.put(task.getId(), task);
        counter++;
    }

    public void remove(int id){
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

    public void changeTitle(int id, String title){
        tasks.get(id).setTitle(title);
    }

    public Task get(int id){
        return tasks.get(id);
    }

    public Map<Integer, Task> getTasks() {
        return tasks;
    }

    public void changePriority(int id, Priority priority){
        tasks.get(id).setPriority(priority);
    }

    public void assignUser(int taskId, int userId){
        tasks.get(taskId).assignUser(userId);
    }

    public void unassignUser(int taskId, int userId){
        tasks.get(taskId).unassignUser(userId);
    }

    public Set<Integer> getAssignedUsers(int taskId){
        return tasks.get(taskId).getAssignedUsers();
    }
}
