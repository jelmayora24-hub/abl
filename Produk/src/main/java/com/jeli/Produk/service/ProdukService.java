package com.jeli.produk.service;

import com.jeli.produk.model.Produk;
import com.jeli.produk.repository.ProdukRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdukService {

    @Autowired
    private ProdukRepository produkRepository;

    public List<Produk> getAll() {
        return produkRepository.findAll();
    }

    public Produk getById(Long id) {
        return produkRepository.findById(id).orElse(null);
    }

    public Produk save(Produk produk) {
        return produkRepository.save(produk);
    }

    public void delete(Long id) {
        produkRepository.deleteById(id);
    }
}
