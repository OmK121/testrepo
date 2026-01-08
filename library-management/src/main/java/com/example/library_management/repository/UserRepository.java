package com.example.library_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library_management.model.AppUser;
public interface UserRepository extends JpaRepository<AppUser, Long>{
	AppUser findByUsername(String username);
}

