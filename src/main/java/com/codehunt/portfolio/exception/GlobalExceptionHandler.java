package com.codehunt.portfolio.exception;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(Exception.class)
	public String HandlegenralException(Exception e,RedirectAttributes redirect,HttpServletRequest httpServletRequest ) {
		String header = httpServletRequest.getHeader("referer");
		System.out.println(header);
		redirect.addFlashAttribute("result","something went worng");

		return "redirect:"+ header;

	}

	@ExceptionHandler(MaxUploadSizeExceededException.class)
	public String genralException(Exception e,RedirectAttributes redirect,HttpServletRequest httpServletRequest ) {
		String header = httpServletRequest.getHeader("referer");
		System.out.println(header);
		redirect.addFlashAttribute("result","File size must be less than 5MB");

		return "redirect:"+ header;

	}

}
