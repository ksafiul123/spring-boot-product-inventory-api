package dev.safi.inventory.repository;

import dev.safi.inventory.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Long> {
}
