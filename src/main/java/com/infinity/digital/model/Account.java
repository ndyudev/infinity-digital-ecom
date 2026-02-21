package com.infinity.digital.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name = "Accounts")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    @Id
    @Column(name = "Username")
    private String userName;
    @Column(name = "Fullname", columnDefinition = "nvarchar(50)")
    private String fullName;
    private String password;
    private String email;
    private String photo;
    private Boolean activated;
    private Boolean admin;

    @OneToMany(mappedBy = "account")
    private List<Order> orders;
}
