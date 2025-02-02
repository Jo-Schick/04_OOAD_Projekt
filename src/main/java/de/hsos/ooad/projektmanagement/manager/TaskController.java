/**
 * Verantwortlich: Lia Siegbert
 */

package de.hsos.ooad.projektmanagement.manager;

import de.hsos.ooad.projektmanagement.model.Priority;
import de.hsos.ooad.projektmanagement.model.Status;
import de.hsos.ooad.projektmanagement.model.Task;

import java.time.LocalDate;
import java.util.*;

public class TaskController implements Controller<Task> {
    private final Map<Integer, Task> tasks = new HashMap<Integer, Task>();
    private int counter = 0;

    /**
     * @return gibt counter zurück, benutzt um die id bei erstellung eines Tasks zu bestimmen
     */
    public int getCounter() {
        return counter;
    }

    /**
     * @param task Task der hinzugefügt werden soll
     */
    public int add(Task task) {
        tasks.put(task.getId(), task);
        return counter++;
    }

    /**
     * @param id id des zu löschendes Tasks
     */
    public void remove(int id){
        tasks.remove(id);
    }

    /**
     * @param id id des Tasks
     * @param status neuer Status
     */
    public void changeStatus(int id, Status status){
        tasks.get(id).setStatus(status);
    }

    /**
     * @param id id des Task
     * @param deadline neue Deadline
     */
    public void changeDeadline(int id, LocalDate deadline){
        tasks.get(id).setDeadline(deadline);
    }

    /**
     * @param id id des Tasks
     * @param description neue Beschreibung
     */
    public void changeDescription(int id, String description){
        tasks.get(id).setDescription(description);
    }

    /**
     * @param id id des Task
     * @param title neuer Titel
     */
    public void changeTitle(int id, String title){
        tasks.get(id).setTitle(title);
    }

    /**
     * @param id id des Task
     * @return gesuchte Task
     */
    public Task get(int id){
        return tasks.get(id);
    }

    /**
     * @return alle Task, id ist der schlüssel
     */
    public Map<Integer, Task> getTasks() {
        return tasks;
    }

    /**
     * @param id id es Tasks
     * @param priority neue Priorität
     */
    public void changePriority(int id, Priority priority){
        tasks.get(id).setPriority(priority);
    }

    /**
     * Einen User einem Task zuweisen
     *
     * @param taskId id des Tasks
     * @param userId id des Users
     */
    public void assignUser(int taskId, int userId){
        tasks.get(taskId).assignUser(userId);
    }

    /**
     * Zuweisung eines Users wieder entfernen
     *
     * @param taskId id des Tasks
     * @param userId id des Users
     */
    public void unassignUser(int taskId, int userId){
        tasks.get(taskId).unassignUser(userId);
    }

    /**
     * @param taskId id des Task
     * @return ids aller zugewiesener Users
     */
    public Set<Integer> getAssignedUsers(int taskId){
        return tasks.get(taskId).getAssignedUsers();
    }
}
