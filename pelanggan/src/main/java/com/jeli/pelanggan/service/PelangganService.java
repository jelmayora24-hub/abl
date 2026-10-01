package com.jeli.pelanggan.service;

import com.jeli.pelanggan.model.Pelanggan;
import com.jeli.pelanggan.repository.PelangganRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PelangganService {

    @Autowired
    private PelangganRepository pelangganRepository;

    public List<Pelanggan> getAll() {
        return pelangganRepository.findAll();
    }

    public Pelanggan getById(Long id) {
        return pelangganRepository.findById(id).orElse(null);
    }

    public Pelanggan save(Pelanggan pelanggan) {
        return pelangganRepository.save(pelanggan);
    }

    public void delete(Long id) {
        pelangganRepository.deleteById(id);
    }
}
