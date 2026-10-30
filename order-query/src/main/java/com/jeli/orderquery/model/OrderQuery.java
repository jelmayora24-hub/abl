package com.jeli.orderquery.model;

import jakarta.persistence.*;

@Entity
@Table(name = "order_query")
public class OrderQuery {
    @Id
    private Long id;
    private Long pelangganId;
    private Long produkId;
    private Integer jumlah;
    private Double total;
    private String tanggal;

    public OrderQuery() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPelangganId() { return pelangganId; }
    public void setPelangganId(Long pelangganId) { this.pelangganId = pelangganId; }
    public Long getProdukId() { return produkId; }
    public void setProdukId(Long produkId) { this.produkId = produkId; }
    public Integer getJumlah() { return jumlah; }
    public void setJumlah(Integer jumlah) { this.jumlah = jumlah; }
    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
}
