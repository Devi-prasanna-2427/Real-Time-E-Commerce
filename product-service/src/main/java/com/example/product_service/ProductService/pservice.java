package com.example.product_service.ProductService;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.product_service.Entity.Product;
import com.example.product_service.repository.ProductRepo;

@Service
public class pservice {
	private final ProductRepo repo;

    public pservice(ProductRepo repo) {
        this.repo = repo;
    }
 
    //create
    public Product save(Product product) {
        return repo.save(product);
    }

    //read
    public List<Product> getAll() {
        return repo.findAll();
    }
    
    public Product getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
    
    //update
    public Product update(Long id, Product product) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());

        return repo.save(existing);
    }

    //delete
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
