package com.infinity.digital.common;

import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public interface BaseService<T, ID> {
    T save(T entity);

    void delete(ID id);

    T findById(ID id);

    List<T> findAll();

    Page<T> findAll(Pageable pageable);
}
