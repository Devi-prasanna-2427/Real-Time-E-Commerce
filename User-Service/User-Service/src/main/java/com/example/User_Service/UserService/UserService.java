package com.example.User_Service.UserService;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.User_Service.Entity.user;
import com.example.User_Service.UserRepository.UserRepository;

@Service
public class UserService {
	private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public user save(user user) {
        return repo.save(user);
    }

    public List<user> getAll() {
        return repo.findAll();
    }
    public user update(Long id, user user) {
        user existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());

        return repo.save(existing);
    }

    // ❌ DELETE
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
