package com.elearning.Controller;

import java.beans.PropertyEditorSupport;
import java.security.Principal;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.elearning.Entity.User;
import com.elearning.Repository.UserRepository;

@Controller
@RequestMapping("/profile")
public class ProfileController {

	@Autowired
	private UserRepository userService;

	// Solve dateOfBirth problem using formatter
	@InitBinder
	public void initBinder(WebDataBinder binder) {
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		binder.registerCustomEditor(LocalDate.class, new PropertyEditorSupport() {
			@Override
			public void setAsText(String text) throws IllegalArgumentException {
				if (text != null && !text.trim().isEmpty()) {
					try {
						setValue(LocalDate.parse(text, dateFormatter));
					} catch (DateTimeException e) {
						throw new IllegalArgumentException("Invalid date format. Please use yyyy-MM-dd");
					}
				} else {
					setValue(null);
				}
			}

			@Override
			public String getAsText() {
				LocalDate value = (LocalDate) getValue();
				return (value != null ? value.format(dateFormatter) : "");
			}
		});

	}

	// new
	private static final Logger logger = LoggerFactory.getLogger(ProfileController.class);

	@GetMapping
	public String viewProfile(Model model, Principal principal, @AuthenticationPrincipal Optional<User> currentUser) {
		String username = principal.getName();

		logger.debug("Fetching profile for user:{}", username);

		userService.findByUsername(username).ifPresent(user -> model.addAttribute("user", user));
		currentUser = userService.findByUsername(username);
		if (currentUser != null) {
			return "profile";
		} else {
			return "redirect:/users/login";
		}
	}

	@PostMapping("/update")
	public String updateProfile(User user, Principal principal, Model model) {
		String currentUserUsername = principal.getName();

		logger.debug("Updating profile for user: {}", currentUserUsername);

		userService.findByUsername(currentUserUsername).ifPresent(existingUser -> {
			existingUser.setName(user.getName());
			existingUser.setEmail(user.getEmail());
			existingUser.setDateOfBirth(user.getDateOfBirth());
			existingUser.setGender(user.getGender());

			logger.debug("Updated User details: Name={},Email={},DateOfBirth={},Gender={}", existingUser.getName(),
					existingUser.getEmail(), existingUser.getDateOfBirth(), existingUser.getGender());

			userService.save(existingUser);
			logger.debug("Date of Birth being sent to view: {}", user.getDateOfBirth());

			
			model.addAttribute("user", existingUser);
			model.addAttribute("successMessage", "Profile updated successfully!");
		});
		return "profile";
	}

}
