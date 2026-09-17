package com.jeli.Produk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jeli.Produk.entity.JenisProduct;
import com.jeli.Produk.entity.Product;
import com.jeli.Produk.repository.JenisProductRepository;
import com.jeli.Produk.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired 
    private ProductRepository productRepository;

    @Autowired
    private JenisProductRepository jenisProductRepository;

    public List<Product> getAllProducts(Long idjenis) {
        if (idjenis != null) {
            return productRepository.findByIdJenis(idjenis);
        }
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public Product createProduct(Product product, Long idjenis) {
        JenisProduct jenisProduct = jenisProductRepository.findById(idjenis).orElse(null);
        if (jenisProduct == null) {
            return null;
        }

        product.setIdjenis(idjenis);
        return productRepository.save(product);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        Product existingProduct = productRepository.findById(id).orElse(null);
        if (existingProduct != null) {
            existingProduct.setName(updatedProduct.getName());
            existingProduct.setDescription(updatedProduct.getDescription());
            existingProduct.setPrice(updatedProduct.getPrice());
            return productRepository.save(existingProduct);
        }
        return null;
    }

}
