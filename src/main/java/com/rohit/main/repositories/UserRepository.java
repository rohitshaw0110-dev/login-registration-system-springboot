package com.rohit.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rohit.main.entities.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	User findByEmail(String email);
}
