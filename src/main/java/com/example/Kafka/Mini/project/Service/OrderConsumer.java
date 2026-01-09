package com.example.Kafka.Mini.project.Service;

import com.example.Kafka.Mini.project.Model.Order;
import com.example.Kafka.Mini.project.Repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private OrderRepository repo;

    public OrderConsumer(OrderRepository repo) {
        this.repo = repo;
    }

    @KafkaListener( topics = "${kafka.topic.name}",
            groupId = "order-group")

    public void consume(Order order) {
        System.out.println("Consumed order: " + order);
        repo.save(order);
    }


}
