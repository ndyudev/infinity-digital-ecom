package com.infinity.digital.service.Impl;

import com.infinity.digital.common.AbstractBaseService;
import com.infinity.digital.model.Product;
import com.infinity.digital.repository.ProductRepository;
import com.infinity.digital.service.ProductService;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl extends AbstractBaseService<Product, Long, ProductRepository> implements ProductService {
    public ProductServiceImpl(ProductRepository repository) {
        super(repository);
    }
}
