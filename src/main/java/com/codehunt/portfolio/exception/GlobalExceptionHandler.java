package com.codehunt.portfolio.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(Exception.class)
	public String genralException(Exception e,RedirectAttributes redirect) {
		
		redirect.addFlashAttribute("result","something went worng");
		
		return "redirect:/client/contact";
		
	}

}
