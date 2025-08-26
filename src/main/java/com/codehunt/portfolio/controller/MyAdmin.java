package com.codehunt.portfolio.controller;




import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.codehunt.portfolio.dto.ServiceDTO;
import com.codehunt.portfolio.service.MyService;
import com.codehunt.portfolio.service.ServicesService;
@Controller
@RequestMapping("admin")
public class MyAdmin {



	@Autowired(required=true)
	private MyService myService;
	@Autowired
	private ServicesService servicesService;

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
	@GetMapping("/addService")
	public String addServiceView( ) {

		return "/admin/addService";

	}


	@PostMapping("/addService")
	public String addService(@Valid @ModelAttribute ServiceDTO serviceDTO,
							 BindingResult bindingResult,
							 RedirectAttributes redirectAttributes ,Model model,HttpServletRequest request ) throws IllegalStateException, IOException {

		if (bindingResult.hasErrors()) {
			model.addAttribute("errors", bindingResult.getFieldErrors());
			return "admin/addService";
		}

		if (serviceDTO.getServiceFile() == null || serviceDTO.getServiceFile().isEmpty()) {
			model.addAttribute("errormsg", "File Must be uploaded");
			return "/admin/addService";
		}

		MultipartFile multipartFile = serviceDTO.getServiceFile();
		long size = multipartFile.getSize();
		if(size>(1*1024*1024)) {

			model.addAttribute("errormsg", "File Must be grater than 2 mb ");
			return "/admin/addService";

		}

		String realPath = request.getServletContext().getRealPath("img/services");
		String originalFilename = multipartFile.getOriginalFilename();
		String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
		String uniqueFileName = System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0,6) + ext;
		System.out.println(uniqueFileName);

		Path path = Paths.get(realPath, uniqueFileName);
		File file = path.toFile();
		multipartFile.transferTo(file);
		System.out.println(serviceDTO);
		redirectAttributes.addFlashAttribute("msg", "Submitted Successfully!");
		servicesService.saveServices(serviceDTO, uniqueFileName);
		return "redirect:/admin/addService";
	}

}
