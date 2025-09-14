package com.gio.order.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

import com.gio.order.model.Order;
import com.gio.order.service.OrderService;
import com.gio.order.vo.ResponseTemplate;

@RestController
@RequestMapping("/api/order")
public class OrderController {

  @Autowired
  private OrderService orderService;

  @GetMapping
  public List<Order> getAllOrders(){
    return orderService.getAllOrders();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Order> getOrderById(@PathVariable Long id){
    Order order = orderService.getOrderById(id);
    return order != null ? ResponseEntity.ok(order) : ResponseEntity.notFound().build();
  }

  // @GetMapping(path = "/produk/{id}")
  // public List<ResponseTemplate> getOrderWithProdukById(@PathVariable("id") Long id){
  //   return orderService.getOrderWithProdukById(id);
  // }

  @GetMapping("/produk/{id}")
    public ResponseEntity<List<ResponseTemplate>> getOrderWithProdukById(@PathVariable Long id) {
        List<ResponseTemplate> responseTemplate = orderService.getOrderWithProdukById(id);
        return responseTemplate != null ? ResponseEntity.ok(responseTemplate): ResponseEntity.notFound().build();
    }

  @PostMapping
  public Order createOrder(@RequestBody Order order){
    return orderService.createOrder(order);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> deleteOrder(@PathVariable Long id){
    orderService.deleteOrder(id);
    return ResponseEntity.ok().build();
  }
}
