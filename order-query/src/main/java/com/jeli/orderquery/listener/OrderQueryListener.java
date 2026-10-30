package com.jeli.orderquery.listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jeli.orderquery.model.OrderQuery;
import com.jeli.orderquery.repository.OrderQueryRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderQueryListener {

    @Autowired
    private OrderQueryRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    @RabbitListener(queues = "order_event_queue")
    public void receiveOrderEvent(String jsonMessage) throws JsonProcessingException {
        OrderQuery data = objectMapper.readValue(jsonMessage, OrderQuery.class);
        repository.save(data);
    }
}
