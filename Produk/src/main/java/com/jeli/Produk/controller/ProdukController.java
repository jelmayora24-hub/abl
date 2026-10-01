package com.jeli.produk.controller;

import com.jeli.produk.model.Produk;
import com.jeli.produk.service.ProdukService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produk")
public class ProdukController {

    @Autowired
    private ProdukService produkService;

    @GetMapping
    public List<Produk> getAll() {
        return produkService.getAll();
    }

    @GetMapping("/{id}")
    public Produk getById(@PathVariable Long id) {
        return produkService.getById(id);
    }

    @PostMapping
    public Produk create(@RequestBody Produk produk) {
        return produkService.save(produk);
    }

    @PutMapping("/{id}")
    public Produk update(@PathVariable Long id, @RequestBody Produk produk) {
        produk.setId(id);
        return produkService.save(produk);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        produkService.delete(id);
    }
}
