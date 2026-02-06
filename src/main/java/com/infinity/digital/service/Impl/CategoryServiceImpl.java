package com.infinity.digital.service.Impl;

import com.infinity.digital.common.AbstractBaseService;
import com.infinity.digital.model.Category;
import com.infinity.digital.repository.CategoryRepository;
import com.infinity.digital.service.CategoryService;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl extends AbstractBaseService<Category, String, CategoryRepository> implements CategoryService {
    public CategoryServiceImpl(CategoryRepository repository) {
        super(repository);
    }
}
