package com.jeli.Produk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.jeli.Produk.entity.JenisProduct;
import com.jeli.Produk.entity.Product;
import com.jeli.Produk.repository.JenisProductRepository;
import com.jeli.Produk.repository.ProductRepository;

@SpringBootApplication
public class ProdukApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProdukApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(JenisProductRepository jenisRepo, ProductRepository productRepo) {
		return args -> {
			JenisProduct j1 = jenisRepo.save(new JenisProduct(1L, "Elektronik"));
			JenisProduct j2 = jenisRepo.save(new JenisProduct(2L, "Pakaian"));

			Product p1 = new Product("Mouse", "Mouse Wireless", 100000.0);
			p1.setIdjenis(j1.getId());
			productRepo.save(p1);

			Product p2 = new Product("Keyboard", "Keyboard Mechanical", 250000.0);
			p2.setIdjenis(j1.getId());
			productRepo.save(p2);

			Product p3 = new Product("Kaos Polos", "Bahan Katun Combed", 50000.0);
			p3.setIdjenis(j2.getId());
			productRepo.save(p3);
		};
	}

}
