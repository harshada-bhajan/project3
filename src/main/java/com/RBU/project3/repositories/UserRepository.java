package com.RBU.project3.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RBU.project3.Entities.User;

public interface UserRepository extends JpaRepository<User, Long>{
	Optional<User> findByEmail(String email);
}
