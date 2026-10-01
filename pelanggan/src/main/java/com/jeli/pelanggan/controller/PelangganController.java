package com.jeli.pelanggan.controller;

import com.jeli.pelanggan.model.Pelanggan;
import com.jeli.pelanggan.service.PelangganService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pelanggan")
public class PelangganController {

    @Autowired
    private PelangganService pelangganService;

    @GetMapping
    public List<Pelanggan> getAll() {
        return pelangganService.getAll();
    }

    @GetMapping("/{id}")
    public Pelanggan getById(@PathVariable Long id) {
        return pelangganService.getById(id);
    }

    @PostMapping
    public Pelanggan create(@RequestBody Pelanggan pelanggan) {
        return pelangganService.save(pelanggan);
    }

    @PutMapping("/{id}")
    public Pelanggan update(@PathVariable Long id, @RequestBody Pelanggan pelanggan) {
        pelanggan.setId(id);
        return pelangganService.save(pelanggan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        pelangganService.delete(id);
    }
}
