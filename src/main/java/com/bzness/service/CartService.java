package com.bzness.service;

import com.bzness.DTO.CartDTO;
import com.bzness.Mapper.Converter;
import com.bzness.entity.Cart;
import com.bzness.entity.Product;
import com.bzness.entity.User;
import com.bzness.repository.CartRepository;
import com.bzness.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    public List<CartDTO> allCartItems() {
        User user = userService.getUser();
        List<Cart> byUserid = cartRepository.findByUserid(user.getUserid());
        return byUserid.stream().map(Converter::cartToCartDTO).toList();
    }

    public CartDTO addToCart(long id) {
        Product p = productService.getProductById(id);
        Cart cart;
        Optional<Cart> item = Optional.ofNullable(cartRepository.findByUseridAndProductid(userService.getUser().getUserid(), p.getId()));
        if (item.isPresent()) {
            cart = item.get();
            cart.setQuantity(item.get().getQuantity() + 1);
            p.setStock(p.getStock() - 1);
            productRepository.save(p);
            cartRepository.save(cart);
        } else {
            cart = new Cart();
            cart.setProductid(p.getId());
            cart.setUserid(userService.getUser().getUserid());
            cart.setName(p.getName());
            cart.setImg(p.getImg());
            cart.setQuantity(1);
            p.setStock(p.getStock() - 1);
            productRepository.save(p);
            cartRepository.save(cart);
        }
        return Converter.cartToCartDTO(cart);
    }

    public CartDTO increaseQuantity(long id) {
        Cart cart = cartRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("not found"));
        Product productById = productService.getProductById(cart.getProductid());
        if (productById.getStock() < cart.getQuantity()) {
            cart.setQuantity(cart.getQuantity() + 1);
            return Converter.cartToCartDTO(cartRepository.save(cart));
        }
        return null;
    }

    public CartDTO decreaseQuantity(long id) {
        Cart cart = cartRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("not found"));
        if (cart.getQuantity() > 0) {
            cart.setQuantity(cart.getQuantity() - 1);
            return Converter.cartToCartDTO(cartRepository.save(cart));
        }
        return null;
    }

    public String clearCart() {
        cartRepository.deleteAll();
        return "empty";
    }

    public String removeItemById(long id) {
        cartRepository.deleteById(id);
        return "item removed";
    }
}
