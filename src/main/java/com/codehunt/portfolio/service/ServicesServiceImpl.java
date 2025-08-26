package com.codehunt.portfolio.service;

import java.time.LocalDateTime;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codehunt.portfolio.dto.ServiceDTO;
import com.codehunt.portfolio.entity.ServiceEntity;
import com.codehunt.portfolio.repo.MyServiceRepo;

@Service
public class ServicesServiceImpl implements ServicesService {

	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private MyServiceRepo myServiceRepo ;
	
	@Override
	public ServiceEntity saveServices(ServiceDTO serviceDTO, String fileName) {
		ServiceEntity Serventity = modelMapper.map(serviceDTO, ServiceEntity.class);
		Serventity.setFileName(fileName);
		Serventity.setDateTime(LocalDateTime.now().toString());
		
		return myServiceRepo.save(Serventity);
	}

	@Override
	public List<ServiceEntity> readAllServices() {
		// TODO Auto-generated method stub
		return myServiceRepo.findAll();
	}

}
