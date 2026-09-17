package com.jeli.Produk.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jeli.Produk.entity.JenisProduct;
import com.jeli.Produk.entity.Product;
import com.jeli.Produk.service.JenisProductService;
import com.jeli.Produk.service.ProductService;

@RestController
@RequestMapping("/api/produk")
public class ProductController {

    private final ProductService productService;
    private final JenisProductService jenisProductService;

    public ProductController(
            ProductService productService,
            JenisProductService jenisProductService) {
        this.productService = productService;
        this.jenisProductService = jenisProductService;
    }

    @GetMapping
    public List<Product> getAllProducts(
            @RequestParam(required = false) Long idjenis) {
        return productService.getAllProducts(idjenis);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        return product == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(
            @RequestParam Long idjenis,
            @RequestBody Product product) {
        Product savedProduct = productService.createProduct(product, idjenis);
        return savedProduct == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(savedProduct);
    }

    @GetMapping("/jenis")
    public List<JenisProduct> getAllJenisProducts() {
        return jenisProductService.getAllJenisProducts();
    }

    @GetMapping("/jenis/{id}")
    public ResponseEntity<JenisProduct> getJenisProductById(@PathVariable Long id) {
        JenisProduct jenisProduct = jenisProductService.getJenisProductById(id);
        return jenisProduct == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(jenisProduct);
    }

    @PostMapping("/jenis")
    public ResponseEntity<JenisProduct> createJenisProduct(
            @RequestBody JenisProduct jenisProduct) {
        return ResponseEntity.ok(jenisProductService.createJenisProduct(jenisProduct));
    }
}
