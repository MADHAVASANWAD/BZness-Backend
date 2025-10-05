package com.bzness.controller;

import com.bzness.DTO.*;
import com.bzness.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/api")
public class AdminController {

    @Autowired
    private CategoriService categoriService;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @Autowired
    private CartService cartService;



    // Product Apis  ---------------------------------------------------------------------

    @GetMapping("/getallProducts")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public List<ProductDTO> getAllProducts() {
        return productService.AllProducts();
    }

    @PostMapping("/insertProduct")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ProductDTO insertProduct(@ModelAttribute ProductDTO dto) {
        return productService.insertProduct(dto);
    }

    @DeleteMapping("deleteProduct")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteProduct(@PathVariable int id) {
        return productService.deleteProduct(id);
    }

    @PatchMapping("/updateProduct/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ProductDTO updateProduct(@PathVariable long id, @ModelAttribute ProductDTO dto) {
        return productService.updateProduct(id, dto);
    }

// Category Apis -------------------------------------------------------------------------

    @GetMapping("/getallCategories")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public List<CategoryDTO> getAllCategories() {
        return categoriService.allCategories();
    }

    @PostMapping("/insertCategory")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public CategoryDTO insertCategory(@ModelAttribute CategoryDTO dto) {
        return categoriService.insertCategory(dto);
    }

    @DeleteMapping("/deleteCategory/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteCategory(@PathVariable int id) {
        return categoriService.deleteCategory(id);
    }


    // user Apis -----------------------------------------------------------------------

    @GetMapping("/getallusers")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public List<UserDTO> getAllusers() {
        return userService.allUsers();
    }

    @PostMapping("/insertUser")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public UserDTO insertUser(@ModelAttribute UserDTO dto) {
        return userService.insertUser(dto);
    }

    @PatchMapping("/updateUser")
    public UserDTO updateUser(@PathVariable long id, @ModelAttribute UserDTO dto) {
        return userService.updateUser(id, dto);
    }

    @DeleteMapping("/deleteUser/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteUser(@PathVariable long id) {
        return userService.deleteUser(id);
    }

    @GetMapping("/profile")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public UserDTO getProfile() {
        return userService.profile();
    }

    //Order Apis ---------------------------------------------------------------------

    @GetMapping("/getallorders")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public List<OrderDTO> AllOrders() {
        return orderService.AllOrders();
    }

    @GetMapping("/getOrderById/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public OrderDTO getOrderById(@PathVariable String id) {
        return orderService.getOrderById(id);
    }

    @PostMapping("/placeOrder")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public String insertOrder(@PathVariable String cname,@PathVariable int phone) {
        return orderService.insertOrder(cname,phone);
    }

    @DeleteMapping("/deleteOrder/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteOrder(@PathVariable String id) {
        return orderService.deleteOrder(id);
    }

    // Cart Apis-------------------------------------------------------------------------------

    @GetMapping("/getallCart")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public List<CartDTO> AllCart() {
        return cartService.allCartItems();
    }

    @PostMapping("/insertIntoCart/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public CartDTO insertIntoCart(@PathVariable long id) {
        return cartService.addToCart(id);
    }

    @PatchMapping("/increaseQ/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public CartDTO increaseQ(@PathVariable long id) {
        return cartService.increaseQuantity(id);
    }

    @PatchMapping("/decreaseQ/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    public CartDTO decreaseQ(@PathVariable long id) {
        return cartService.decreaseQuantity(id);
    }

    @DeleteMapping("/deleteCartById/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteCartItemById(@PathVariable long id) {
        return  cartService.removeItemById(id);
    }

    @DeleteMapping("/deleteCart")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteCart() {
        return cartService.clearCart();
    }


}
