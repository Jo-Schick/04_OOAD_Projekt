package de.hsos.ooad.projektmanagement.tasks;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class Task {
    private int id;
    private String title;
    private String description;
    private Date deadline;
    private Date createDate;
    private Status status;
    private User author;
    private Priority priority;
    private Set<Integer> assignedUsers = new HashSet<>();

    public Task(int id, String title, String description, Date deadline, Date createDate, Status status, User author, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.createDate = createDate;
        this.status = status;
        this.author = author;
        this.priority = priority;
    }

    public int getId() {
        return id;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public User getAuthor() {
        return author;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Priority getPriority() {
        return priority;
    }

    public void assignUser(int userId) {
        assignedUsers.add(userId);
    }

    public void unassignUser(int userId) {
        assignedUsers.remove(userId);
    }

    public Set<Integer> getAssignedUsers() {
        return assignedUsers;
    }
}
