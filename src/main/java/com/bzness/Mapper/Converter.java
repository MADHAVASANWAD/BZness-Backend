package com.bzness.Mapper;

import com.bzness.DTO.*;
import com.bzness.entity.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;


public class Converter {

    private final PasswordEncoder passwordEncoder;

    public Converter(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }


    public static Product productDtoToProduct(ProductDTO dto) {
        byte[] bytes = null;
        try {
            MultipartFile file = dto.getFile();
            bytes = file.getBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setCategories(dto.getCategories());
        product.setDescription(dto.getDescription());
        product.setImg(bytes);
        return product;
    }

    public static ProductDTO productToProductDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setStock(product.getStock());
        dto.setCategories(product.getCategories());
        dto.setDescription(product.getDescription());
        dto.setBase64String(Base64.getEncoder().encodeToString(product.getImg()));
        return dto;
    }

    public static Category categoryDtoToCategory(CategoryDTO dto) {
        byte[] bytes = null;
        try {
            MultipartFile file = dto.getFile();
            bytes = file.getBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Category category = new Category();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setImg(bytes);
        return category;
    }

    public static CategoryDTO CategoryToCategoryDTO(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        dto.setBase64String(Base64.getEncoder().encodeToString(category.getImg()));
        return dto;
    }

    public static Order orderDtoToOrder(OrderDTO dto) {
        byte[] bytes = null;
        try {
            MultipartFile file = dto.getFile();
            bytes = file.getBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Order order = new Order();
        order.setCustomername(dto.getCustomername());
        order.setPhone(dto.getPhone());
        order.setName(dto.getName());
        order.setPrice(dto.getPrice());
        order.setQuantity(dto.getQuantity());
        order.setPaymethod(dto.getPaymethod());
        order.setImg(bytes);
        return order;
    }

    public static OrderDTO orderToOrderDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setCustomername(order.getCustomername());
        dto.setPhone(order.getPhone());
        dto.setName(order.getName());
        dto.setQuantity(order.getQuantity());
        dto.setPrice(order.getPrice());
        dto.setBase64String(Base64.getEncoder().encodeToString(order.getImg()));
        dto.setLocalDateTime(order.getLocalDateTime());
        return dto;
    }


    public User userDtoToUser(UserDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhone(dto.getPhone());
        user.setName(dto.getName());
        user.setAddress(dto.getAddress());
        user.setRole(dto.getRole());
        try {
            user.setImg(dto.getFile().getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return user;
    }

    public static UserDTO userToUserDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setUserid(user.getUserid());
        dto.setUsername(user.getUsername());
        dto.setPassword(user.getPassword());
        dto.setAddress(user.getAddress());
        dto.setRole(user.getRole());
        dto.setPhone(user.getPhone());
        dto.setName(user.getName());
        dto.setBase64String(Base64.getEncoder().encodeToString(user.getImg()));
        return dto;
    }


   /* public static Cart cartDtoToCart(CartDTO dto) {
        byte[] bytes = null;
        try {
            MultipartFile file = dto.getFile();
            bytes = file.getBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Cart cart = new Cart();
        cart.setName(dto.getName());
        cart.setPrice(dto.getPrice());
        cart.setStock(dto.getStock());
        cart.setCategories(dto.getCategories());
        cart.setDescription(dto.getDescription());
        cart.setImg(bytes);
        return cart;
    }*/

    public static CartDTO cartToCartDTO(Cart s) {
        CartDTO dto = new CartDTO();
        dto.setCartid(s.getCartid());
        dto.setUserid(s.getUserid());
        dto.setProductid(s.getProductid());
        dto.setName(s.getName());
        dto.setPrice(s.getPrice());
        dto.setQuantity(s.getQuantity());
        dto.setBase64String(Base64.getEncoder().encodeToString(s.getImg()));
        return dto;
    }

}
