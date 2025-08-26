package com.codehunt.portfolio.service;

import java.util.List;

import com.codehunt.portfolio.dto.ServiceDTO;
import com.codehunt.portfolio.entity.ServiceEntity;

public interface ServicesService {

	ServiceEntity saveServices(ServiceDTO serviceDTO ,String fileName);
	List<ServiceEntity> readAllServices();
}
