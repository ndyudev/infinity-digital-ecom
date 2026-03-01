package com.infinity.digital.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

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
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;
    private String image;
    @NotNull(message = "Giá không được để trống")
    @Min(value = 0, message = "Giá không được âm")
    private Double price;
    @Column(name = "CreateDate")
    LocalDate createDate = LocalDate.now();
    private Boolean available; // 0 = còn hàng , 1 = hết hàng

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 0, message = "Số lượng không được âm")
    private Integer quantity;

    @Column(name = "isActive")
    private Boolean isActive; // true = hiển thị, false = ẩn

    @NotNull(message = "Vui lòng chọn danh mục")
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
