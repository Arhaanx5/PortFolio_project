package com.codehunt.portfolio.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codehunt.portfolio.entity.ServiceEntity;

@Repository
public interface MyServiceRepo extends JpaRepository<ServiceEntity, Integer> {

}
