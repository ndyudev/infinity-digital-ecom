package com.infinity.digital.service.Impl;

import com.infinity.digital.common.AbstractBaseService;
import com.infinity.digital.model.Order;
import com.infinity.digital.repository.OrderRepository;
import com.infinity.digital.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl extends AbstractBaseService<Order, Long, OrderRepository> implements OrderService {
    public OrderServiceImpl(OrderRepository repository) {
        super(repository);
    }

    @Override
    public List<Order> findByUsername(String username) {
        return repository.findByAccount_UserNameOrderByCreateAtDesc(username);
    }
}
