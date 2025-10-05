package com.bzness.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {

    private int orderid;

    private String customername;

    private int phone;

    private String name;

    private double price;

    private int quantity;

    private byte[] img;

    private String base64String;

    private MultipartFile file;

    private String paymethod;

    private String localDateTime;
}
