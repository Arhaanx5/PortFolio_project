package com.codehunt.portfolio.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class ServiceDTO {

    @NotBlank(message = "title is required")
    @Size(min = 5, max = 50, message = "Title must be between 5 and 50 characters")
    private String title;

  

    @NotBlank(message = "discription is required")
    @Size(min =8 , max = 100, message = "discription must be between 8 and 100 characters")
    private String discription;
    private MultipartFile ServiceFile;
}  