package com.bzness.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartDTO {

    private long cartid;

    private long productid;

    private long userid;

    private String name;

    private double price;

    private byte[] img;

    private String base64String;

    private MultipartFile file;

    private int quantity;


}
