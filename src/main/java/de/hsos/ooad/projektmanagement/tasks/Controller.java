/**
 * Verantwortlich: Lia Siegbert
 */

package de.hsos.ooad.projektmanagement.tasks;

public interface Controller<T> {
    public int add(T o);
    public void remove(int id);
    public T get(int id);
}
