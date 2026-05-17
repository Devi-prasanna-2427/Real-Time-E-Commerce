package com.example.inventory_service.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventory_service.Entity.Inventory;
import com.example.inventory_service.Iservice.IService;

@RestController
@RequestMapping("/inventory")
public class IController {
	private final IService service;

    public IController(IService service) {
        this.service = service;
    }

    @PostMapping
    public Inventory create(@RequestBody Inventory inv) {
        return service.save(inv);
    }

    @GetMapping
    public List<Inventory> getAll() {
        return service.getAll();
    }
}
