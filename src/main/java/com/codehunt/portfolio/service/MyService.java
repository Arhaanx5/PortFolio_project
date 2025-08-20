package com.codehunt.portfolio.service;

import java.util.List;

import com.codehunt.portfolio.dto.ContactDTO;
import com.codehunt.portfolio.entity.ContactEntity;

public interface MyService {

	ContactEntity insert(ContactDTO contactDTO);
	Boolean isContactEmailExists(String email);
	List<ContactEntity> readAllContact();
	
	public void deleteContactById(int id);

}
