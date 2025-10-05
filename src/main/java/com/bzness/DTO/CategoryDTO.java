package com.bzness.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO {

    private int id;

    private String name;

    private String description;

    private byte[] img;

    private String base64String;

    private MultipartFile file;
}
