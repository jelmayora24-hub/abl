package com.jeli.Produk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jeli.Produk.entity.JenisProduct;
import com.jeli.Produk.repository.JenisProductRepository;

@Service
public class JenisProductService {

    private final JenisProductRepository jenisProductRepository;

    public JenisProductService(JenisProductRepository jenisProductRepository) {
        this.jenisProductRepository = jenisProductRepository;
    }

    public List<JenisProduct> getAllJenisProducts() {
        return jenisProductRepository.findAll();
    }

    public JenisProduct getJenisProductById(Long id) {
        return jenisProductRepository.findById(id).orElse(null);
    }

    public JenisProduct createJenisProduct(JenisProduct jenisProduct) {
        return jenisProductRepository.save(jenisProduct);
    }
}
