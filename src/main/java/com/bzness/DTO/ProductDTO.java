package com.bzness.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private int id;

    private String name;

    private String description;

    private double price;

    private int stock;

    private String categories;

    private byte[] img;

    private String base64String;

    private MultipartFile file;
}
