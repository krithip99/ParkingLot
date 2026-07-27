package Repository;

import Entity.BaseEntity;

import java.util.List;

public interface Repository<T extends BaseEntity> {
    T save(T entity);
    T getById(int id);
    List<T> getAll();
}
