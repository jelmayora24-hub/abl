package com.jeli.Produk.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class JenisProduct {

    @Id
    private Long id;

    private String jenis;

    public JenisProduct() {
    }

    public JenisProduct(String jenis) {
        this.jenis = jenis;
    }

    public JenisProduct(Long id, String jenis) {
        this.id = id;
        this.jenis = jenis;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }
}
