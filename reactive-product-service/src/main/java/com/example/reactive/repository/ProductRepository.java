package com.example.reactive.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import com.example.reactive.model.Product;
import reactor.core.publisher.Flux;
public interface ProductRepository extends ReactiveCrudRepository<Product,Long> {
	Flux<Product> findByCategory(String category);
}
