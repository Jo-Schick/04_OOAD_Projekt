/**
 * Verantwortlich: Lia Siegbert
 * Mitwirkend: Jonas Schick
 */

package de.hsos.ooad.projektmanagement.manager;

import de.hsos.ooad.projektmanagement.model.*;

import java.time.LocalDate;
import java.util.*;

public class Manager {
    private static Manager instance;
    private ProjectController pc = new ProjectController();
    private TaskController tc = new TaskController();
    private UserController uc = new UserController();

    private User currentUser;

    /**
     * @return der Manager als singleton pattern
     */
    public static Manager getInstance() {
        if (instance == null) {
            instance = new Manager();
        }
        return instance;
    }

    /**
     * @param name Name des Projektes
     * @param description Beschreibung des Projektes
     * @param deadline Deadline des Projektes
     * @param createDate Datum an dem das Projekt erstellt wird
     */
    public int addProject(String name, String description, LocalDate deadline, LocalDate createDate, User author) {
        return pc.add(new Project(pc.getCounter(), name, description, deadline, createDate, author));
    }

    /**
     * @param taskId id des Tasks, welcher in ein anderes Projekt verschoben werden soll
     * @param newProjectId id des neuen Projektes der Task
     * @param oldProjectId id des alten Projektes der Task
     */
    public void changeProject(int taskId, int newProjectId, int oldProjectId) {
        pc.changeProject(taskId, newProjectId, oldProjectId);
    }

    /**
     * @param id id des zu löschenden Projektes
     */
    public void removeProject(int id) {
        pc.remove(id);
    }

    /**
     * @param id id des Projektes das gesucht wird
     * @return Projekt
     */
    public Project getProject(int id) {
        return pc.get(id);
    }

    /**
     * @return Map mit ids des Projektes als key und namen als value
     */
    public Map<Integer, String> getAllProjects() {
        return pc.getAllProjects();
    }

    /**
     * @param title Titel des Tasks
     * @param description Beschreibung des Tasks
     * @param deadline Deadline des Tasks
     * @param createDate Datum an dem der Task erstellt wurde
     * @param status Status des Tasks
     * @param projectId Id des projects, zu dem der Task gehört
     * @param author Author des Tasks
     * @param priority Priorität des Tasks
     */
    public int addTask(String title, String description, LocalDate deadline, LocalDate createDate, Status status, int projectId, User author, Priority priority) {

        int taskId = tc.getCounter();
        tc.add(new Task(taskId, title, description, deadline, createDate, status, author, priority));
        pc.addTask(projectId, taskId);
        return taskId;
    }

    /**
     * @param id id des zu entfernenden Tasks
     */
    public void removeTask(int id) {
        tc.remove(id);
    }

    /**
     * @param name Name des Users
     * @param email Email des Users
     */
   public void addUser(String name, String email) {
        uc.add(new User(uc.getCounter(), name, email));
   }

    /**
     * @param id id des users, welcher entfern werten soll
     */
   public void removeUser(int id) {
        uc.remove(id);
   }

    /**
     * @param taskId id des Tasks
     * @param userId id des users der dem Task zugewiesen werden soll
     */
   public void assignTask(int taskId, int userId) {
        tc.assignUser(taskId, userId);
   }

    /**
     * @param taskId id des Tasks
     * @param userId id des users der nicht mehr zu dem Task zugewiesen sein soll
     */
   public void unassignTask(int taskId, int userId) {
        tc.unassignUser(taskId, userId);
   }

    /**
     * @param id id des Users
     * @return gesuchter User
     */
   public User getUser(int id) {
        return uc.get(id);
   }

    /**
     * @param id id des Tasks
     * @return gesuchter Task
     */
   public Task getTask(int id) {
        return tc.get(id);
   }

    /**
     * @param projectId id des Projektes
     * @return alle Tasks des Projektes als ArrayList
     */
   public List<Task> getTasksByProject(int projectId) {
       HashSet<Integer> tasksIDs = pc.getTasksIDs(projectId);

       ArrayList<Task> tasks = new ArrayList<>();
       for(Integer taskID : tasksIDs) {
           tasks.add(tc.get(taskID));
       }

       return tasks;
   }

    /**
     * @param taskId id des tasks
     * @return alle Users des Tasks
     */
   public List<User> getUsersByTask(int taskId) {
        ArrayList<User> users = new ArrayList<>();
        Set<Integer> userIDs = tc.getAssignedUsers(taskId);
        for(Integer userID : userIDs) {
            users.add(uc.get(userID));
        }
        return users;
   }

    /**
     * @param projectId id des Projekts
     * @return alle Users des Projekts
     */
    public List<User> getUsersByProject(int projectId) {
        ArrayList<User> users = new ArrayList<>();
        Set<Integer> userIDs = pc.getAssignedUsers(projectId);
        for(Integer userID : userIDs) {
            users.add(uc.get(userID));
        }
        return users;
    }

    /**
     * @param userId id des Projekts
     * @return alle Users des Projekts
     */
    public List<Project> getProjectsByUser(int userId) {
        ArrayList<Project> projects = new ArrayList<>();
        for (Map.Entry<Integer, String> entry : pc.getAllProjects().entrySet()) {
            Project project = pc.get(entry.getKey());
            if (project.getAssignedUsers().contains(userId) || project.getAuthor().getId() == userId) {
                projects.add(project);
            }
        }
        return projects;
    }

    /**
     * @param projectId id des Projekts
     * @param userId id des users der dem Projekt zugewiesen werden soll
     */
    public void assignProject(int projectId, int userId) {
        pc.assignUser(projectId, userId);
    }

    /**
     * @param projectId id des Projekts
     * @param userId id des users der nicht mehr zu dem Projekt zugewiesen sein soll
     */
    public void unassignProject(int projectId, int userId) {
        pc.unassignUser(projectId, userId);
    }

    /**
     * @param id id des tasks
     * @param priority Priority die im Task gesetzt werden soll
     */
   public void changeTaskPriority(int id, Priority priority) {
        tc.changePriority(id, priority);
   }

    public void changeTaskStatus(int id, Status newStatus) {
        tc.changeStatus(id, newStatus);
    }

   public Map<Integer, String> getAllUsers() {
       return uc.getAllUsers();
   }

   public User getCurrentUser() {
       return currentUser;
   }

   public void setCurrentUser(User newCurrentUser) {
       currentUser = newCurrentUser;
   }
}
