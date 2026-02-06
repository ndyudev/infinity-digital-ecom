package com.infinity.digital.service.Impl;

import com.infinity.digital.common.AbstractBaseService;
import com.infinity.digital.model.OrderDetail;
import com.infinity.digital.repository.OrderDetailRepository;
import com.infinity.digital.service.OrderDetailService;
import com.infinity.digital.service.ProductService;
import org.springframework.stereotype.Service;

@Service
public class OrderDetailServiceImpl extends AbstractBaseService<OrderDetail,Long, OrderDetailRepository> implements OrderDetailService {
    public OrderDetailServiceImpl(OrderDetailRepository repository) {
        super(repository);
    }
}
