package com.bzness.service;

import com.bzness.Mapper.Converter;
import com.bzness.DTO.ProductDTO;
import com.bzness.entity.Product;
import com.bzness.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<ProductDTO> AllProducts() {
        List<Product> all = productRepository.findAll();
        return all.stream().map(Converter::productToProductDTO).toList();
    }

    public Product getProductById(long id) {
        return productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("not found"));
    }

    public ProductDTO insertProduct(ProductDTO dto) {
        Product product = Converter.productDtoToProduct(dto);
        return Converter.productToProductDTO(productRepository.save(product));
    }


    public ProductDTO updateProduct(long id, ProductDTO product) {
        Product p = productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("not found"));

        if (!product.getName().isEmpty()) p.setName(product.getName());
        if (!product.getDescription().isEmpty()) p.setDescription(product.getDescription());
        if (!product.getFile().isEmpty()) {
            try {
                p.setImg(product.getFile().getBytes());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        if (!product.getCategories().isEmpty()) p.setCategories(product.getCategories());
        if (product.getPrice() != 0) p.setPrice(product.getPrice());

        return Converter.productToProductDTO(productRepository.save(p));
    }

    public String deleteProduct(long id) {
        productRepository.deleteById(id);
        return "product deleted";
    }


}
