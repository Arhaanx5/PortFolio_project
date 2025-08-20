package com.codehunt.portfolio.entity;



import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

import lombok.Data;

@Data
@Entity
public class ContactEntity {
	
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
	private String name;
	
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    @Column(unique = true, nullable = false)  // ✅ ensures unique email in DB
    private String email;
	
	 private String subject;
	 private String message;
	 private String date;

}
