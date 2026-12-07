package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyCatalogApplication implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    public static void main(String[] args) {
        SpringApplication.run(MyCatalogApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        productRepository.save(
                new Product("Холодильник", "Бирюса", 10000, "Россия"));
        productRepository.save(
                new Product("Холодильник", "Минск", 7000, "Беларусь"));
        productRepository.save(
                new Product("Холодильник", "Samsung", 10000, "Казахстан"));
        productRepository.save(
                new Product("Холодильник", "ЗиЛ", 100000, "СССР"));
        productRepository.save(
                new Product("Морозильник", "Бирюса", 2000, "Россия"));

    }

}