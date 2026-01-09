package com.example.Kafka.Mini.project.Controller;

import com.example.Kafka.Mini.project.Model.Order;
import com.example.Kafka.Mini.project.Service.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping   // ✅ THIS WAS MISSING
    public String createOrder(@RequestBody Order order) {
        producer.sendOrder(order);
        return "Order sent successfully to Kafka!";
    }
}
