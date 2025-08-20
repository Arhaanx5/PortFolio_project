package com.codehunt.portfolio.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codehunt.portfolio.entity.ContactEntity;

@Repository
public interface MyJpaRepository extends JpaRepository<ContactEntity, Integer> {
	
	
	Boolean existsByEmail(String email);
	
	
}
