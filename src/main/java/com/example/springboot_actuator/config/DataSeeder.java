package com.example.springboot_actuator.config;

import com.example.springboot_actuator.entity.Product;
import com.example.springboot_actuator.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner initDatabase(ProductRepository productRepository){
        return args -> {
            if(productRepository.count() == 0) {

                Product p1 = new Product();
                p1.setName("Monitor Xiaomi");
                p1.setStock(5);
                productRepository.save(p1);

                Product p2 = new Product();
                p2.setName("Laptop Canggih");
                p2.setStock(2);
                productRepository.save(p2);

                System.out.println("Data berhasil ditambahkan ke database");
            }
        };
    }
}
