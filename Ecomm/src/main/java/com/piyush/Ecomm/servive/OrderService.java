package com.piyush.Ecomm.servive;

import com.piyush.Ecomm.dto.OrderDTO;
import com.piyush.Ecomm.dto.OrderItemDTO;
import com.piyush.Ecomm.model.OrderItem;
import com.piyush.Ecomm.model.Orders;
import com.piyush.Ecomm.model.Product;
import com.piyush.Ecomm.model.User;
import com.piyush.Ecomm.repo.Ordersrepo;
import com.piyush.Ecomm.repo.Productrepo;
import com.piyush.Ecomm.repo.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    private Productrepo productrepo;
    @Autowired
   private Userrepo userrepo;
    @Autowired
    private Ordersrepo ordersrepo;
    public OrderDTO placeorder(Long userid, Map<Long, Integer> productQuantities, double totalAmount) {
        User user = userrepo.findById(userid)
                .orElseThrow(() -> new RuntimeException("user is not found"));
        Orders orders=new Orders();
        orders.setUser(user);
        orders.setOrderDate(new Date());
        orders.setStatus("pending");
        orders.setTotalAmount(totalAmount);

        List <OrderItem> orderItem =new ArrayList<>();
        List<OrderItemDTO> orderItemDtos=new ArrayList<>();

        for (Map.Entry<Long,Integer> entry:productQuantities.entrySet()){ //Entry is pre interface in java used to take out one key value pair of map
           Product product= productrepo.findById(entry.getKey())
                    .orElseThrow(()-> new RuntimeException("product not found"));

           OrderItem orderItem1=new OrderItem();
           orderItem1.setOrders(orders);
           orderItem1.setProduct(product);
           orderItem1.setQuantity(entry.getValue());
           orderItem.add(orderItem1);

           orderItemDtos.add(new OrderItemDTO(product.getName(),product.getPrice(),entry.getValue()));
        }
        orders.setOrderItems(orderItem);
        Orders saveOrder = ordersrepo.save(orders);
        return new OrderDTO(saveOrder.getId(),saveOrder.getTotalAmount(),saveOrder.getStatus()
                            ,saveOrder.getOrderDate(),orderItemDtos);
    }

    public List<OrderDTO> getallorder() {
        List<Orders> orders = ordersrepo.findAllOrdersWithUsers();
        return orders.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private OrderDTO convertToDTO(Orders orders) {
        List<OrderItemDTO> OrderItems = orders.getOrderItems().stream()
                .map(item -> new OrderItemDTO(
                        item.getProduct().getName(),
                        item.getProduct().getPrice(),
                        item.getQuantity())).collect(Collectors.toList());
        return new OrderDTO(
                orders.getId(),
                orders.getTotalAmount(),
                orders.getStatus(),
                orders.getOrderDate(),
                orders.getUser()!= null ? orders.getUser().getName() : "Unknow",
                orders.getUser()!=null ? orders.getUser().getEmail() : "Unknow",
                OrderItems
                );
    }

    public List<OrderDTO> getOrderByUser(Long userid) {
        Optional<User> userOp = userrepo.findById(userid);   //optional is use for to save form null pointer
                                                               //exception
        if(userOp.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        User user = userOp.get();
        List<Orders> orderlist = ordersrepo.findByUser(user);
        return orderlist.stream().map(this :: convertToDTO).collect(Collectors.toList());
    }
    }

