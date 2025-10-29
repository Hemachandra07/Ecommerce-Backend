package com.klu.s14_backend;


import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepo extends JpaRepository<User, String> {

	public User findByEmail(String email);
	
}

