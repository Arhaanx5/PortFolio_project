package com.codehunt.portfolio.service;



import java.time.LocalDateTime;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codehunt.portfolio.dto.ContactDTO;
import com.codehunt.portfolio.entity.ContactEntity;
import com.codehunt.portfolio.repo.MyJpaRepository;

@Service
public class MyServiceImp implements MyService {
	
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private MyJpaRepository jpaRepository;

	@Override
	public ContactEntity insert(ContactDTO contactDTO ) {

		ContactEntity entity = modelMapper.map(contactDTO,ContactEntity.class);
		entity.setDate(LocalDateTime.now().toString());
		
		return jpaRepository.save(entity);
	}

	@Override
	public Boolean isContactEmailExists(String email) {
		
		return jpaRepository.existsByEmail(email);
	}

	@Override
	public List<ContactEntity> readAllContact() {
		// TODO Auto-generated method stub
		return jpaRepository.findAll();
	}

	@Override
	public void deleteContactById(int id) {
		
		jpaRepository.deleteById(id);
		
	}

}
