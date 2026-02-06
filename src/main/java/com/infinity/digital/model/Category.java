package com.infinity.digital.model;

import jakarta.persistence.*;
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
    private String id;
    @Column(name = "name", columnDefinition = "nvarchar(50)")
    private String name;
    @OneToMany(mappedBy = "category")
    List<Product> products;
}
