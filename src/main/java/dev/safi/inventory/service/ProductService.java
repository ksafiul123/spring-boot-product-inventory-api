package dev.safi.inventory.service;

import dev.safi.inventory.entity.Product;
import dev.safi.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private static final Logger logger =
            LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository repository;

    public Product create(Product product) {
        logger.info("Creating product with SKU: {}",  product.getSku());
        return repository.save(product);
    }

    public List<Product> getAll() {
        logger.info("Fetching all products");
        return repository.findAll();
    }

    public Product getById(Long id) {
        logger.info("Fetching product with id: {}", id);
        return repository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Product with id: {} not found", id);
                    return new RuntimeException("Product not found with id: " + id);
                });
    }

    public Product update(Long id, Product updatedProduct) {
        logger.info("Updating product with id: {}", id);

        Product existing = getById(id);

        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setSku(updatedProduct.getSku());
        existing.setPrice(updatedProduct.getPrice());
        existing.setQuantity(updatedProduct.getQuantity());
        existing.setStatus(updatedProduct.getStatus());

        return repository.save(existing);
    }

    public void delete(Long id) {
        logger.warn("Deleting product with id: {}", id);

        Product product = getById(id);
        repository.delete(product);
    }
}
