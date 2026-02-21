package com.infinity.digital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Categories")
public class Category {
    @Id
    @NotBlank(message = "Mã danh mục không được để trống")
    @Size(min = 1, max = 4, message = "Mã danh mục tối đa 4 ký tự")
    @Pattern(regexp = "^[a-zA-Z0-9]*$", message = "Mã danh mục không được chứa ký tự đặc biệt")
    private String id;
    @Column(name = "name", columnDefinition = "nvarchar(50)")
    @NotBlank(message = "Tên danh mục không được để trống")
    @Size(max = 50, message = "Tên danh mục tối đa 50 ký tự")
    @Pattern(regexp = "^[a-zA-Z0-9\\s\\p{L}]+$", message = "Tên danh mục không được chứa ký tự đặc biệt")
    private String name;
    @OneToMany(mappedBy = "category")
    List<Product> products;
}
