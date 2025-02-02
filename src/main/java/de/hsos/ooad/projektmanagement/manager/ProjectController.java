/**
 * Verantwortlich: Lia Siegbert
 * Mitwirkend: Jonas Schick
 */

package de.hsos.ooad.projektmanagement.manager;

import de.hsos.ooad.projektmanagement.model.Project;

import java.util.*;

public class ProjectController implements Controller<Project> {
    private Map<Integer, Project> projects = new HashMap<>();
    private int counter = 0;

    /**
     * @return gibt counter zurück, benutzt um die id bei erstellung eines Projektes zu bestimmen
     */
    public int getCounter(){
        return counter;
    }

    /**
     * @param project Project, welches zur Liste hinzugefügt wird
     */
    public int add(Project project) {
        projects.put(project.getId(), project);
        return counter++;
    }

    /**
     * @param id id des zu löschenden Projektes
     */
    public void remove(int id) {
        projects.remove(id);
    }

    /**
     * @param id id des geforderten Projektes
     * @return
     */
    public Project get(int id) {
        return projects.get(id);
    }

    /**
     * @param projectId id des Projektes
     * @return ids aller Tasks des Projektes
     */
    public HashSet<Integer> getTasksIDs(int projectId) {
        return projects.get(projectId).getTasks();
    }

    /**
     * Fügt einen Task zu einem Projekt hinzu
     *
     * @param projectId id des Projektes
     * @param taskId id der Task
     */
    public void addTask(int projectId, int taskId) {
       projects.get(projectId).addTask(taskId);

    }

    /**
     * Verschiebt einen Task von einem Projekt in ein anderes
     *
     * @param taskId id des Tasks
     * @param newProjectId id des Alten Projektes
     * @param oldProjectId id des Neuen Projektes
     */
    public void changeProject(int taskId, int newProjectId, int oldProjectId) {
        projects.get(oldProjectId).removeTask(taskId);
        projects.get(newProjectId).addTask(taskId);
    }

    /**
     * @return eine Map aus ids als key und namen als string
     */
    public Map<Integer, String> getAllProjects() {
        Map<Integer, String> map = new HashMap<>();
        for (Project project : projects.values()) {
            map.put(project.getId(), project.getName());
        }
        return map;
    }

    /**
     * Einen User einem Task zuweisen
     *
     * @param projectId id des Tasks
     * @param userId id des Users
     */
    public void assignUser(int projectId, int userId){
        projects.get(projectId).assignUser(userId);
    }

    /**
     * Zuweisung eines Users wieder entfernen
     *
     * @param projectId id des Tasks
     * @param userId id des Users
     */
    public void unassignUser(int projectId, int userId){
        projects.get(projectId).unassignUser(userId);
    }

    /**
     * @param projectId id des Task
     * @return ids aller zugewiesener Users
     */
    public Set<Integer> getAssignedUsers(int projectId){
        return projects.get(projectId).getAssignedUsers();
    }

}
