package com.kafka.orderconsumer.service;

import com.kafka.orderconsumer.dto.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumerService {

    private static final Logger log = LoggerFactory.getLogger(OrderConsumerService.class);

    @KafkaListener(
            topics = "${kafka.topic.name}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(Order order) {
        log.info("Received Order from Kafka: orderId={}, customerName={}, amount={}, status={}",
                order.getOrderId(), order.getCustomerName(), order.getAmount(), order.getStatus());
    }
}
