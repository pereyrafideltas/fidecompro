package repo;

import java.util.List;

public interface Repository<T> {

    List<T> all();

    void add(T o);
}
