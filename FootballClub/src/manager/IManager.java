package manager;

import java.util.List;

public interface IManager<T> {
    void add(T obj);
    T search(String id);
    void update(String id, T newObj);
    void remove(String id); 
    List<T> list();
}
