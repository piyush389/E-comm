package com.piyush.Ecomm.controller;

import com.piyush.Ecomm.dto.OrderDTO;
import com.piyush.Ecomm.model.OrderRequest;
import com.piyush.Ecomm.servive.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class OrderController {
    @Autowired
    OrderService orderService;
    @PostMapping("/place/{userid}")
    public OrderDTO placeorder(@PathVariable Long userid, @RequestBody OrderRequest orderRequest){
        return orderService.placeorder(userid,orderRequest.getProductQuantities(),orderRequest.getTotalAmount());
    }
    @GetMapping("/all-orders")
    public List<OrderDTO>  getallorder(){
        return orderService.getallorder();
    }
    @GetMapping("/get/{userid}")
    public List<OrderDTO> getOrderByUser(@PathVariable Long userid){
        return orderService.getOrderByUser(userid);
    }
}
