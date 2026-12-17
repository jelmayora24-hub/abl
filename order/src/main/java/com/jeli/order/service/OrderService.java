package com.jeli.order.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jeli.order.model.Order;
import com.jeli.order.repository.OrderRepository;
import com.jeli.order.vo.DataEmail;
import com.jeli.order.vo.Pelanggan;
import com.jeli.order.vo.Produk;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Service
@Slf4j
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    public List<Order> getAll() {
        log.info("Mengambil semua data order");
        return orderRepository.findAll();
    }

    public Order getById(Long id) {
        log.info("Mencari order dengan id: {}", id);
        return orderRepository.findById(id).orElse(null);
    }

    public Order save(Order order) throws JsonProcessingException {
        log.info("Membuat order baru untuk produkId: {} dan pelangganId: {}", order.getProdukId(), order.getPelangganId());
        Produk produk = restTemplate.getForObject("http://PRODUK/api/produk/" + order.getProdukId(), Produk.class);
        Pelanggan pelanggan = restTemplate.getForObject("http://PELANGGAN/api/pelanggan/" + order.getPelangganId(), Pelanggan.class);

        order.setTanggal(LocalDate.now().toString());
        order.setTotal(produk.getHarga() * order.getJumlah());

        Order orderSimpan = orderRepository.save(order);
        log.info("Order berhasil disimpan dengan id: {}", orderSimpan.getId());

        String eventJson = objectMapper.writeValueAsString(orderSimpan);
        rabbitTemplate.convertAndSend("order_event_queue", eventJson);

        DataEmail dataEmail = new DataEmail(
                orderSimpan.getId(),
                orderSimpan.getTanggal(),
                pelanggan.getNama(),
                pelanggan.getEmail(),
                produk.getNama(),
                orderSimpan.getJumlah(),
                orderSimpan.getTotal()
        );

        String emailJson = objectMapper.writeValueAsString(dataEmail);
        rabbitTemplate.convertAndSend("order_email_queue", emailJson);

        return orderSimpan;
    }

    public Order update(Long id, Order orderBaru) throws JsonProcessingException {
        Order orderLama = orderRepository.findById(id).orElse(null);
        orderLama.setProdukId(orderBaru.getProdukId());
        orderLama.setPelangganId(orderBaru.getPelangganId());
        orderLama.setJumlah(orderBaru.getJumlah());
        return save(orderLama);
    }

    public void delete(Long id) {
        orderRepository.deleteById(id);
    }
}
