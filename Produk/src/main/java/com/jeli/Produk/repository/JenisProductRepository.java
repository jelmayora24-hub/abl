package com.jeli.Produk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jeli.Produk.entity.JenisProduct;

@Repository
public interface JenisProductRepository extends JpaRepository<JenisProduct, Long> {
}
