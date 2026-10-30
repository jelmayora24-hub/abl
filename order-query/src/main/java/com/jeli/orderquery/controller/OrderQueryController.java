package com.jeli.orderquery.controller;

import com.jeli.orderquery.model.OrderQuery;
import com.jeli.orderquery.service.OrderQueryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/order")
public class OrderQueryController {

    @Autowired
    private OrderQueryService service;

    @GetMapping
    public List<OrderQuery> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        return service.getByIdWithDetails(id);
    }
}
