package com.infinity.digital.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Orders")
@Entity
@Getter
@Setter
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "CreateDate")
    private LocalDate createAt = LocalDate.now();
    private String address;

    @ManyToOne()
    @JoinColumn(name = "Username")
    private Account account;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderDetail> orderDetails;

    // Constructor cho id tự tăng
    public Order(Account account, LocalDate createAt, String address, List<OrderDetail> orderDetails) {
        super();
        this.account = account;
        this.createAt = createAt;
        this.address = address;
        this.orderDetails = orderDetails;
    }
}
