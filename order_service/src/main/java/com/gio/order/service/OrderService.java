package com.gio.order.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.gio.order.model.Order;
import com.gio.order.repository.OrderRepository;
import com.gio.order.vo.Pelanggan;
import com.gio.order.vo.Produk;
import com.gio.order.vo.ResponseTemplate;

@Service
public class OrderService {
  // @Autowired
  // private DiscoveryClient discoveryClient;
  @Autowired
  private OrderRepository orderRepository;

  @Autowired
  private RestTemplate restTemplate;

  public List<Order> getAllOrders(){
    return orderRepository.findAll();
  }

  public Order getOrderById (Long id){
    return orderRepository.findById(id).orElse(null);
  }

  public List<ResponseTemplate> getOrderWithProdukById(Long id){
        List<ResponseTemplate> responseList = new ArrayList<>();
        Order order = getOrderById(id);
        if (order == null){
          return null;
        }
        Produk produk = restTemplate.getForObject("http://localhost:8081/api/v1/produk/"
                + order.getProductId(), Produk.class);
        Pelanggan pelanggan = restTemplate.getForObject("http://localhost:8081/api/v1/pelanggan/"
                + order.getPelangganId(), Pelanggan.class);
        ResponseTemplate vo = new ResponseTemplate();
        vo.setOrder(order);
        vo.setProduk(produk);
        vo.setPelanggan(pelanggan);
        responseList.add(vo);
        return responseList;
    }

  public Order createOrder (Order order){
    return orderRepository.save(order);
  }

  public void deleteOrder (Long id){
    orderRepository.deleteById(id);
  }
}
