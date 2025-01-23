package de.hsos.ooad.projektmanagement.tasks;

import java.util.HashMap;
import java.util.Map;

public class User {
    private int id;
    private String name;
    private String email;
    private final Map<Integer, Task> assigned = new HashMap<Integer, Task>();

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void assignTask(Task task) {
        assigned.put(task.getId(), task);
    }

    public void unassignTask(Task task) {
        assigned.remove(task.getId());
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
