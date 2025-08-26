package com.codehunt.portfolio.controller;




import com.codehunt.portfolio.service.ServicesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.codehunt.portfolio.dto.ContactDTO;
import com.codehunt.portfolio.service.MyService;
import com.codehunt.portfolio.validation.FirstCheck;
@Controller
@RequestMapping("client")
public class MyController {


	@Autowired
	private ServicesService servicesService;

	@Autowired(required=true)
	private MyService myService;

	@GetMapping("/home")
	public String home() {
		return "index";
		
	}
	@PostMapping("/saveContact")
	public String saveContact(@Validated @ModelAttribute ContactDTO contactDTO,BindingResult bindingResult, RedirectAttributes redirectAttributes,Model model) {
		
		if(bindingResult.hasErrors()) {
		
			model.addAttribute("errors",bindingResult.getFieldErrors());
			return "contact";
		}
		
		if(myService.isContactEmailExists(contactDTO.getEmail())) {
			redirectAttributes.addFlashAttribute("successMessage", "Your message has been allreday sent!");
		    return "redirect:/client/contact";
		}
		
		System.out.println(myService.insert(contactDTO));
	    redirectAttributes.addFlashAttribute("successMessage", "Your message has been sent!");

	    // Redirect to GET mapping for contact page (PRG pattern)
	    return "redirect:/client/contact";
		
	}
	@GetMapping("/contact")
	public String contact() {
		return "contact";
		
	}
	@GetMapping("/about")
	public String about() {
		return "about";
		
	}
	@GetMapping("/services")


		public String services(Model model) {
			model.addAttribute("listOfAllServies",servicesService.readAllServices());
		return "services";

	}


	
	
}
