package com.bzness.entity;

import jakarta.persistence.*;
import jdk.jfr.Timestamp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "orders")
public class Order {

    @Id
    @Column(length = 120)
    @GeneratedValue(strategy = GenerationType.UUID)
    private String orderid;

    private long productid;

    private long userid;

    @Column(length = 50)
    private String customername;

    @Column(length = 10)
    private int phone;

    @Column(length = 50)
    private String name;

    @Column(length = 10)
    private int quantity;

    @Column(length = 10)
    private double price;

    @Lob
    private byte[] img;

    @Column(length = 10)
    private String paymethod;

    @Timestamp
    private String localDateTime;

}
