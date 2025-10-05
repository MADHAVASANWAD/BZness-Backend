package com.bzness.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 50)
    private String name;

    @Column(length = 200)
    private String description;

    @Column(length = 10)
    private int stock;

    @Column(length = 10)
    private double price;

    @Column(length = 50)
    private String categories;

    @Lob
    private byte[] img;

}
