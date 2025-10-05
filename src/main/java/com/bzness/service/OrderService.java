package com.bzness.service;

import com.bzness.DTO.CartDTO;
import com.bzness.Mapper.Converter;
import com.bzness.DTO.OrderDTO;
import com.bzness.entity.Cart;
import com.bzness.entity.Order;
import com.bzness.entity.User;
import com.bzness.repository.CartRepository;
import com.bzness.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private CartService cartService;

    @Autowired
    private CartRepository cartRepository;


    public List<OrderDTO> AllOrders() {
        List<Order> all = orderRepository.findAll();
        return all.stream().map(Converter::orderToOrderDTO).toList();
    }

    public OrderDTO getOrderById(String id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("not found"));
        return Converter.orderToOrderDTO(order);
    }

    public String insertOrder(String cname, int phone) {
        List<Cart> list = cartRepository.findByUserid(userService.getUser().getUserid());
        Order order = null;
        if (!list.isEmpty()) {
            for (Cart c : list) {
                order = new Order();
                order.setProductid(c.getProductid());
                order.setUserid(c.getUserid());
                order.setCustomername(cname);
                order.setPhone(phone);
                order.setName(c.getName());
                order.setQuantity(c.getQuantity());
                order.setPrice(c.getPrice());
                order.setImg(c.getImg());
                orderRepository.save(order);
            }
            cartRepository.deleteAll();
        }else {
            return "";
        }
        return "Your Order Successfully Placed.";
    }

    public String deleteOrder(String id) {
        orderRepository.deleteById(id);
        return "order deleted";
    }


}
