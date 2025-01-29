package de.hsos.ooad.projektmanagement.tasks;

import javafx.scene.paint.Color;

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
        pc.add(new Project(pc.getCounter(), name, description, deadline, createDate, color));
    }

    public void changeProject(int taskId, int newProjectId, int oldProjectId) {
        pc.changeProject(taskId, newProjectId, oldProjectId);
    }

    public void removeProject(int id) {
        pc.remove(id);
    }

    public Project getProject(int id) {
        return pc.get(id);
    }

    public Map<Integer, String> getAllProjects() {
        return pc.getAllProjects();
    }

    public void addTask(String title, String description, Date deadline, Date createDate, Status status, int projectId, User author, Priority priority) {

        int taskId = tc.getCounter();
        tc.add(new Task(taskId, title, description, deadline, createDate, status, author, priority));
        pc.addTask(projectId, taskId);
    }

    public void removeTask(int id) {
        tc.remove(id);
    }

   public void addUser(String name, String email) {
        uc.add(new User(uc.getCounter(), name, email));
   }

   public void removeUser(int id) {
        uc.remove(id);
   }

   public void assignTask(int taskId, int userId) {
        tc.assignUser(taskId, userId);
   }

   public void unassignTask(int taskId, int userId) {
        tc.unassignUser(taskId, userId);
   }

   public User getUser(int id) {
        return uc.get(id);
   }

   public Task getTask(int id) {
        return tc.get(id);
   }

   public ArrayList<Task> getTasksByProject(int projectId) {
       HashSet<Integer> tasksIDs = new HashSet<>();
       tasksIDs = pc.getTasksIDs(projectId);

       ArrayList<Task> tasks = new ArrayList<>();
       for(Integer taskID : tasksIDs) {
           tasks.add(tc.get(taskID));
       }

       return tasks;
   }

   public ArrayList<User> getUsersByTask(int taskId) {
        ArrayList<User> users = new ArrayList<>();
        Set<Integer> userIDs = tc.getAssignedUsers(taskId);
        for(Integer userID : userIDs) {
            users.add(uc.get(userID));
        }
        return users;
   }

   public void changeTaskPriority(int id, Priority priority) {
        tc.changePriority(id, priority);
   }
}
