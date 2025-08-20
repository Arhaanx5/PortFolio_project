package com.codehunt.portfolio.controller;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.codehunt.portfolio.service.MyService;
@Controller
@RequestMapping("admin")
public class MyAdmin {
	
	
	
	@Autowired(required=true)
	private MyService myService;

	@GetMapping("/home")
	public String home() {
		return "admin/adminHome";
		
	}
	@GetMapping("/readAllContact")
	public String readContact(Model model ) {
		model.addAttribute("contactData",myService.readAllContact());
		return "admin/readAllContact";
		
	}
	
	@GetMapping("/deleteContactById")
	public String deleteContactById(@RequestParam int id, Model model ) {
		myService.deleteContactById(id);
		
		model.addAttribute("msg","msg deleted");
		return "redirect:/admin/readAllContact";
		
	}
	
}
