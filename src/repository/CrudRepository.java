package repository;

import java.util.List;

public interface CrudRepository<T> {

    void insert(T data);

    void update(T data);

    void delete(int id);

    T findById(int id);

    List<T> findAll();
}