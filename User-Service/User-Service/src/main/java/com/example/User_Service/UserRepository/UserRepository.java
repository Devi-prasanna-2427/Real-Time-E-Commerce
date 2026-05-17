package com.example.User_Service.UserRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.User_Service.Entity.user;


public interface UserRepository extends JpaRepository<user, Long> {

}
