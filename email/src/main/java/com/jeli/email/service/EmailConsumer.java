package com.jeli.email.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jeli.email.model.DataEmail;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailConsumer {

    @Autowired
    private EmailService emailService;

    @Autowired
    private ObjectMapper objectMapper;

    @RabbitListener(queues = "order_email_queue")
    public void receiveOrderEmail(String jsonString) throws JsonProcessingException {
        DataEmail data = objectMapper.readValue(jsonString, DataEmail.class);

        String subject = "Struk Pembelian Order #" + data.getOrderId();
        String body = "Halo " + data.getNamaPelanggan() + ",\n\n"
                + "Terima kasih telah melakukan pemesanan. Berikut rincian order Anda:\n"
                + "ID Order : " + data.getOrderId() + "\n"
                + "Tanggal  : " + data.getTanggal() + "\n"
                + "Produk   : " + data.getNamaProduk() + "\n"
                + "Jumlah   : " + data.getJumlah() + "\n"
                + "Total    : Rp " + data.getTotal() + "\n\n"
                + "Salam,\nToko Jeli";

        emailService.sendMessage(data.getEmailPelanggan(), subject, body);
    }
}
