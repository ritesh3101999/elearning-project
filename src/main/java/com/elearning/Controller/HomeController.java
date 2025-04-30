package com.elearning.Controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.elearning.Service.UserService;

@Controller
public class HomeController {

	@Autowired
	private UserService userService;

	@GetMapping("/")
	public String home() {
		return "redirect:/users/login"; 
	}

	@GetMapping("/home")
	public String home(Model model, Principal principal, Authentication authentication, String errorMessage) {
		model.addAttribute("authorityRole", authentication.getAuthorities());
		String name = userService.getName(principal.getName());
		model.addAttribute("fullName", name);
		model.addAttribute("firstName", extractFirstName(name));

		if (errorMessage != null) {
			model.addAttribute("errorMessage", errorMessage);
		}
		return "home";
	}

	private String extractFirstName(String fullName) {
		if (fullName == null || fullName.isEmpty()) {
			return "";
		} // Split the name and return the first part
		return fullName.split(" ")[0];
	}
}
