package com.jeli.Produk.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jeli.Produk.entity.Produk;

@RestController
@RequestMapping("/api/produk")
public class ProdukController {

	@GetMapping
	public List<Produk> getAllProduk() {
		List<Produk> produks = List.of(
				new Produk(1, "Mouse", 100000, "Merk 1"),
				new Produk(2, "Keyboard", 200000, "Merk 2"),
				new Produk(3, "Monitor", 300000, "Merk 3"));

		return produks;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produk> getProdukById(@PathVariable("id") int id) {
		if (id == 1) {
			return ResponseEntity.ok(
					new Produk(1, "Mouse", 100000, "Merk 1"));
		}
		return ResponseEntity.notFound().build();
	}
}