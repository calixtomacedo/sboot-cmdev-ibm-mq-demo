package br.com.cmdev.ibmmq.demo.rest;

import br.com.cmdev.ibmmq.demo.domain.Order;
import br.com.cmdev.ibmmq.demo.domain.Product;
import br.com.cmdev.ibmmq.demo.service.OrderPublisherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/v1/api/order")
public class OrderController {

    private final OrderPublisherService service;

    public OrderController(OrderPublisherService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Product product) {
        var order = new Order(UUID.randomUUID().toString(), product);
        this.service.publish(order);
        return ResponseEntity.ok(order);
    }
}
