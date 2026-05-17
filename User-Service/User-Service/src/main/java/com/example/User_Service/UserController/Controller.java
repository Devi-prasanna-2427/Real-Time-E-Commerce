package com.example.User_Service.UserController;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.User_Service.Entity.user;
import com.example.User_Service.UserService.UserService;

@RestController
@RequestMapping("/users")
public class Controller {
	private final UserService service;

    public Controller(UserService service) {
        this.service = service;
    }

    @PostMapping
    public user create(@RequestBody user user) {
        return service.save(user);
    }

    @GetMapping
    public List<user> getAll() {
        return service.getAll();
    }
 // 🔄 UPDATE
    @PutMapping("/{id}")
    public user update(@PathVariable Long id, @RequestBody user user) {
        return service.update(id, user);
    }

    // ❌ DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "User deleted successfully";
    }
}
