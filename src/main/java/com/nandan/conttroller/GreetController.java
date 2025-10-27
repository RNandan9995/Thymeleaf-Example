package com.nandan.conttroller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GreetController {

	
	@GetMapping("/welcome")
	public String getWelcome(Model model) {
		model.addAttribute("msg", "Welcome to my thymeleaf Project..!!!");
		return "index";
		
	}
	
	@GetMapping("/greet")
	public String getGreet(Model model) {
		model.addAttribute("msg", "Welcome to my 2 thymeleaf Project..!!!");
		return "index";
		
	}
}
