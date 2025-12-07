package org.example.inventoryservice;

import org.example.inventoryservice.entities.Product;
import org.example.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}
	@Bean
	CommandLineRunner start(ProductRepository productRepository) {
		return args -> {
			productRepository.save(Product.builder()
					.name("computer")
					.price(34000.0)
					.quantity(40)
					.build());

			productRepository.save(Product.builder()
					.name("Printer")
					.price(1200.0)
					.quantity(20)
					.build());

			productRepository.save(Product.builder()
					.name("Smart Phone")
					.price(2500.0)
					.quantity(10)
					.build());
		};
	}

}
