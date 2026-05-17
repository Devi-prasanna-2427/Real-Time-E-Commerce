package com.example.inventory_service.Iservice;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.inventory_service.Entity.Inventory;
import com.example.inventory_service.repository.InventoryRepo;

@Service
public class IService {
	private final InventoryRepo repo;

    public IService(InventoryRepo repo) {
        this.repo = repo;
    }

    public Inventory save(Inventory inventory) {
        return repo.save(inventory);
    }

    public Inventory update(Long id, Inventory inv) {
        Inventory existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory not found"));

        existing.setProductId(inv.getProductId());
        existing.setQuantity(inv.getQuantity());

        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
    public List<Inventory> getAll() {
        return repo.findAll();
    }
}
