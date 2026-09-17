package com.jeli.Produk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jeli.Produk.entity.Product;

@Repository 
public interface ProductRepository extends JpaRepository<Product, Long> {

	@Query(value = "SELECT * FROM product WHERE idjenis = :idjenis", nativeQuery = true)
	List<Product> findByIdJenis(@Param("idjenis") Long idjenis);
}
