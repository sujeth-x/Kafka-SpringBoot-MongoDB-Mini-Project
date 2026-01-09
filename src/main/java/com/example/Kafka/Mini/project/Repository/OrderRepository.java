package com.example.Kafka.Mini.project.Repository;

import com.example.Kafka.Mini.project.Model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order,String > {
}
