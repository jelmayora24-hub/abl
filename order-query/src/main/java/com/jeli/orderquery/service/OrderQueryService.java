package com.jeli.orderquery.service;

import com.jeli.orderquery.model.OrderQuery;
import com.jeli.orderquery.repository.OrderQueryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderQueryService {

    @Autowired
    private OrderQueryRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    public List<OrderQuery> getAll() {
        return repository.findAll();
    }

    public Map<String, Object> getByIdWithDetails(Long id) {
        OrderQuery order = repository.findById(id).orElse(null);
        Object produk = restTemplate.getForObject("http://PRODUK/api/produk/" + order.getProdukId(), Object.class);
        Object pelanggan = restTemplate.getForObject("http://PELANGGAN/api/pelanggan/" + order.getPelangganId(), Object.class);

        Map<String, Object> response = new HashMap<>();
        response.put("order", order);
        response.put("produk", produk);
        response.put("pelanggan", pelanggan);
        return response;
    }
}
