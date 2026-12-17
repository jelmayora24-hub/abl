package com.jeli.pelanggan.service;

import com.jeli.pelanggan.model.Pelanggan;
import com.jeli.pelanggan.repository.PelangganRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class PelangganService {

    @Autowired
    private PelangganRepository pelangganRepository;

    public List<Pelanggan> getAll() {
        log.info("Mengambil semua data pelanggan");
        return pelangganRepository.findAll();
    }

    public Pelanggan getById(Long id) {
        log.info("Mencari pelanggan dengan id: {}", id);
        return pelangganRepository.findById(id).orElse(null);
    }

    public Pelanggan save(Pelanggan pelanggan) {
        log.info("Menyimpan data pelanggan: {}", pelanggan.getNama());
        Pelanggan saved = pelangganRepository.save(pelanggan);
        log.info("Data pelanggan berhasil disimpan dengan id: {}", saved.getId());
        return saved;
    }

    public void delete(Long id) {
        log.info("Menghapus pelanggan dengan id: {}", id);
        pelangganRepository.deleteById(id);
        log.info("Data pelanggan dengan id {} berhasil dihapus", id);
    }
}
