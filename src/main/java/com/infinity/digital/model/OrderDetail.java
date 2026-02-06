package com.infinity.digital.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "OrderDetails")
@Entity
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double price;
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "ProductId")
    private Product product;
    @ManyToOne
    @JoinColumn(name = "OrderId")
    private Order order;

    // Constructor cho id tự tăng
    public OrderDetail(Product product, Order order, Double price, Integer quantity) {
        super();
        this.product = product;
        this.order = order;
        this.price = price;
        this.quantity = quantity;
    }
}
