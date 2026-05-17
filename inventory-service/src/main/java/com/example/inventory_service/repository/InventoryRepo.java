package com.example.inventory_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.inventory_service.Entity.Inventory;

public interface InventoryRepo extends JpaRepository<Inventory, Long> {

}
