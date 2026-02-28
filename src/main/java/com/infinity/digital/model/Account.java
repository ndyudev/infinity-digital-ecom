package com.infinity.digital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
    @NotBlank(message = "Mã tài khoản không được để trống")
    @Size(min = 1, max = 20, message = "Mã tài khoản tối đa 20 ký tự")
    @Pattern(regexp = "^[a-zA-Z0-9]*$", message = "Tên user không được chứa ký tự đặc biệt")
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
