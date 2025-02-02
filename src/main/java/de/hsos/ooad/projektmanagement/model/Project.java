/**
 * Verantwortlich: Lia Siegbert
 * Mitwirkend: Jonas Schick
 */

package de.hsos.ooad.projektmanagement.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Project {
    private int id;
    private String name;
    private String description;
    private LocalDate deadline;
    private LocalDate createDate;
    private User author;
    private Set<Integer> assignedUsers = new HashSet<>();
    private HashSet<Integer> tasks = new HashSet<>();

    /**
     * @param id id es Projektes
     * @param name Name des Projektes
     * @param description Beschreibung des Projektes
     * @param deadline Deadline des Projektes
     * @param createDate Erstelldatum des Projektes
     */
    public Project(int id, String name, String description, LocalDate deadline, LocalDate createDate, User author) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.deadline = deadline;
        this.createDate = createDate;
        this.author = author;
    }

    /**
     * @return Name des Projektes
     */
    public String getName() {
        return name;
    }

    /**
     * @param name neuer Name des Projektes
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return id des Projektes
     */
    public int getId() {
        return id;
    }

    /**
     * @param id id der Taks
     */
    public void addTask(int id) {
        tasks.add(id);
    }

    /**
     * @param id íd der Task
     */
    public void removeTask(int id) {
        tasks.remove(id);
    }

    /**
     * @return id aller Tasks in dem Project
     */
    public HashSet<Integer> getTasks() {
        return tasks;
    }

    /**
     * @return Datum, an dem das Projekt erstellt wurde
     */
    public LocalDate getCreateDate() {
        return createDate;
    }

    /**
     * @return Beschreibung des Projektes
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description neue Beschreibung des Projektes
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @return Deadline des Projektes
     */
    public LocalDate getDeadline() {
        return deadline;
    }

    /**
     * @param deadline neue Deadline des Projektes
     */
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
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

    public User getAuthor() {
        return author;
    }
}
