/**
 * Verantwortlich: Lia Siegbert
 */

package de.hsos.ooad.projektmanagement.manager;

public interface Controller<T> {
    public int add(T o);
    public void remove(int id);
    public T get(int id);
}
