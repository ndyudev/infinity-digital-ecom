package com.infinity.digital.service;

import com.infinity.digital.common.BaseService;
import com.infinity.digital.model.Order;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OrderService extends BaseService<Order, Long> {
    List<Order> findByUsername(String username);
}
