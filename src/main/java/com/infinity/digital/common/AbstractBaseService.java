package com.infinity.digital.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

// Khai báo 3 tham số Generic:
// T: Entity
// ID: Kiểu khóa chính
// R: Repository tương ứng, kế thừa JpaRepository<T, ID>
public abstract class AbstractBaseService<T, ID, R extends JpaRepository<T, ID>> implements BaseService<T, ID> {

    protected R repository;

    public AbstractBaseService(R repository) {
        this.repository = repository;
    }

    @Override
    public T save(T entity) {
        return repository.save(entity);
    }

    @Override
    public T findById(ID id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void delete(ID id) {
        repository.deleteById(id);
    }

    @Override
    public List<T> findAll() {
        return repository.findAll();
    }

    @Override
    public Page<T> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }
}
