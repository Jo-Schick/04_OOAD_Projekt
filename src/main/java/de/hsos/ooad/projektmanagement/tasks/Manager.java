package de.hsos.ooad.projektmanagement.tasks;

import javafx.scene.paint.Color;

import java.util.*;

public class Manager {
    private CategoryController cc = new CategoryController();
    private TaskController tc = new TaskController();
    private UserController uc = new UserController();

    public Manager() {}

    public void addCategory(String name, Color color) {
        cc.addCategory(name, color);
    }

    public void changeCategory(int taskId, int newCategoryId, int oldCategoryId) {
        cc.changeCategory(taskId, newCategoryId, oldCategoryId);
    }

    public void removeCategory(int id) {
        cc.removeCategory(id);
    }

    public void getCategory(int id) {
        cc.getCategory(id);
    }

    public void addTask(String title, String description, Date deadline, Date createDate, Status status, int categoryId, User author) {
        int taskId = tc.addTask(title, description, deadline, createDate, status, author);
        cc.addTask(taskId, categoryId);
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

   public ArrayList<Task> getTasksByCategory(int categoryId) {
       HashSet<Integer> tasksIDs = new HashSet<>();
       tasksIDs = cc.getTasksIDs(categoryId);

       ArrayList<Task> tasks = new ArrayList<>();
       for(Integer taskID : tasksIDs) {
           tasks.add(tc.getTask(taskID));
       }

       return tasks;
   }
}
