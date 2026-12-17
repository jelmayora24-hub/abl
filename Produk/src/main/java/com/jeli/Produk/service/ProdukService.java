package com.jeli.produk.service;

import com.jeli.produk.model.Produk;
import com.jeli.produk.repository.ProdukRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ProdukService {

    @Autowired
    private ProdukRepository produkRepository;

    public List<Produk> getAll() {
        log.info("Mengambil semua data produk");
        return produkRepository.findAll();
    }

    public Produk getById(Long id) {
        log.info("Mencari produk dengan id: {}", id);
        return produkRepository.findById(id).orElse(null);
    }

    public Produk save(Produk produk) {
        log.info("Menyimpan data produk: {}", produk.getNama());
        Produk saved = produkRepository.save(produk);
        log.info("Data produk berhasil disimpan dengan id: {}", saved.getId());
        return saved;
    }

    public void delete(Long id) {
        log.info("Menghapus produk dengan id: {}", id);
        produkRepository.deleteById(id);
        log.info("Data produk dengan id {} berhasil dihapus", id);
    }
}
