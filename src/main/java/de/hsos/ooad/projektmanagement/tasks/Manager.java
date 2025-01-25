package de.hsos.ooad.projektmanagement.tasks;

import javafx.scene.paint.Color;

import java.lang.reflect.Array;
import java.util.*;

public class Manager {
    private static Manager instance;
    private ProjectController pc = new ProjectController();
    private TaskController tc = new TaskController();
    private UserController uc = new UserController();

    public Manager() {}

    public static Manager getInstance() {
        if (instance == null) {
            instance = new Manager();
        }
        return instance;
    }

    public void addProject(String name, String description, Date deadline, Date createDate, Color color) {
        pc.addProject(name, description, deadline, createDate, color);
    }

    public void changeProject(int taskId, int newProjectId, int oldProjectId) {
        pc.changeProject(taskId, newProjectId, oldProjectId);
    }

    public void removeProject(int id) {
        pc.removeProject(id);
    }

    public void setProject(int id) {
        pc.setProject(id);
    }

    public Project getProject(int id) {
        return pc.getProject(id);
    }

    public Map<Integer, String> getAllProjects() {
        return pc.getAllProjects();
    }

    public void addTask(String title, String description, Date deadline, Date createDate, Status status, int projectId, User author) {
        int taskId = tc.addTask(title, description, deadline, createDate, status, author);
        pc.addTask(projectId, taskId);
    }

    public void removeTask(int id) {
        tc.removeTask(id);
    }

   public void addUser(String name, String email) {
        uc.addUser(name, email);
   }

   public void removeUser(int id) {
        uc.removeUser(id);
   }

   public void assignTask(Task task, User user) {
        user.assignTask(task);
   }

   public User getUser(int id) {
        return uc.getUser(id);
   }

   public Task getTask(int id) {
        return tc.getTask(id);
   }

   public ArrayList<Task> getTasksByProject(int projectId) {
       HashSet<Integer> tasksIDs = new HashSet<>();
       tasksIDs = pc.getTasksIDs(projectId);

       ArrayList<Task> tasks = new ArrayList<>();
       for(Integer taskID : tasksIDs) {
           tasks.add(tc.getTask(taskID));
       }

       return tasks;
   }
}
