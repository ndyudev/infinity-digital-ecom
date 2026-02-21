package com.infinity.digital.repository;

import com.infinity.digital.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByAccount_UserNameOrderByCreateAtDesc(String username);
}
