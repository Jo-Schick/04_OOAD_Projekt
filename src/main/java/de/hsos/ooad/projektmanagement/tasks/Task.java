/**
 * Verantwortlich: Lia Siegbert
 */

package de.hsos.ooad.projektmanagement.tasks;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Task {
    private int id;
    private String title;
    private String description;
    private LocalDate deadline;
    private LocalDate createDate;
    private Status status;
    private User author;
    private Priority priority;
    private Set<Integer> assignedUsers = new HashSet<>();

    /**
     * @param id id des Tasks
     * @param title Title des Tasks
     * @param description Beschreibung des Tasks
     * @param deadline Deadline des Tasks
     * @param createDate Erstelldatum des Tasks
     * @param status Status des Tasks
     * @param author Author des Tasks
     * @param priority Priorität des Tasks
     */
    public Task(int id, String title, String description, LocalDate deadline, LocalDate createDate, Status status, User author, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.createDate = createDate;
        this.status = status;
        this.author = author;
        this.priority = priority;
    }

    /**
     * @return id des Tasks
     */
    public int getId() {
        return id;
    }

    /**
     * @return Status des Tasks
     */
    public Status getStatus() {
        return status;
    }

    /**
     * @param status neuer Status des Tasks
     */
    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * @return Deadline des Tasks
     */
    public LocalDate getDeadline() {
        return deadline;
    }

    /**
     * @param deadline neue Deadline des Tasks
     */
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    /**
     * @return Titel des Tasks
     */
    public String getTitle() {
        return title;
    }

    /**
     * @param title neuer Titel des Tasks
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * @return Bschreibung des Tasks
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description neue Beschreibung des Tasks
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @return Erstelldatum des Tasks
     */
    public LocalDate getCreateDate() {
        return createDate;
    }

    /**
     * @return Author des Tasks
     */
    public User getAuthor() {
        return author;
    }

    /**
     * @param priority Priorität des Tasks
     */
    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    /**
     * @return Priorität des Tasks
     */
    public Priority getPriority() {
        return priority;
    }

    /**
     * Einen User dem Task zuweisen
     *
     * @param userId id des Users
     */
    public void assignUser(int userId) {
        assignedUsers.add(userId);
    }

    /**
     * Zuweisung eines Users wieder entfernen
     *
     * @param userId id des Users
     */
    public void unassignUser(int userId) {
        assignedUsers.remove(userId);
    }

    /**
     * @return ids aller zugewiesenen User
     */
    public Set<Integer> getAssignedUsers() {
        return assignedUsers;
    }
}
