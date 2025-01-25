package de.hsos.ooad.projektmanagement.tasks;

import javafx.scene.paint.Color;

import java.lang.reflect.Array;
import java.util.*;

public class Manager {
    private static Manager instance;
    private ProjectController cc = new ProjectController();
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
        cc.addProject(name, description, deadline, createDate, color);
    }

    public void changeProject(int taskId, int newProjectId, int oldProjectId) {
        cc.changeProject(taskId, newProjectId, oldProjectId);
    }

    public void removeProject(int id) {
        cc.removeProject(id);
    }

    public void getProject(int id) {
        cc.getProject(id);
    }

    public void addTask(String title, String description, Date deadline, Date createDate, Status status, int projectId, User author) {
        int taskId = tc.addTask(title, description, deadline, createDate, status, author);
        cc.addTask(projectId, taskId);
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
       tasksIDs = cc.getTasksIDs(projectId);

       ArrayList<Task> tasks = new ArrayList<>();
       for(Integer taskID : tasksIDs) {
           tasks.add(tc.getTask(taskID));
       }

       return tasks;
   }
}
