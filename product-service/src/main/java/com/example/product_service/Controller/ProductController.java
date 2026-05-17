package com.example.product_service.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.product_service.Entity.Product;
import com.example.product_service.ProductService.pservice;

@RestController
@RequestMapping("/products")
public class ProductController {
	private final pservice service;

    public ProductController(pservice service) {
        this.service = service;
    }

    //create
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.save(product);
    }
    
    //get all
    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }
    
    //get by id
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id);
    }
    
    //update
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return service.update(id, product);
    }

 // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Product deleted successfully";
    }

}
