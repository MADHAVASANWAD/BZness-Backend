package com.bzness.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "cart")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long cartid;

    private long productid;

    private long userid;

    @Column(length = 50)
    private String name;

    @Column(length = 10)
    private double price;

    @Lob
    private byte[] img;

    @Column(length = 10)
    private int quantity;


}
