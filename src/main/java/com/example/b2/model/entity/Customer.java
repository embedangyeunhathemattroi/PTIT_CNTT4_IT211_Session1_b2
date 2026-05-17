package com.example.b2.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // tên khách hàng
    @Column(nullable = false)
    private String name;

    // email unique tránh trùng dữ liệu
    @Column(nullable = false, unique = true)
    private String email;
}