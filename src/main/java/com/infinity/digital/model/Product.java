package com.infinity.digital.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", columnDefinition = "nvarchar(50)")
    private String name;
    private String image;
    private Double price;
    @Column(name = "CreateDate")
    LocalDate createDate = LocalDate.now();
    private Boolean available; // 0 = còn hàng , 1 = hết hàng

    private Integer quantity;

    @Column(name = "isActive")
    private Boolean isActive; // true = hiển thị, false = ẩn

    @ManyToOne
    @JoinColumn(name = "CategoryId")
    private Category category;

    @OneToMany(mappedBy = "product")
    private List<OrderDetail> orderDetails;

    // Constructor cho id tự tăng
    public Product(String name, String images, Double price, LocalDate createDate, Boolean available,
            Category category, Integer quantity) {
        super();
        this.name = name;
        this.image = images;
        this.price = price;
        this.createDate = createDate;
        this.available = available;
        this.category = category;
        this.quantity = quantity;
    }
}
