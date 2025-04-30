package com.elearning.Controller;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import com.elearning.Entity.Discussion;
import com.elearning.Entity.User;
import com.elearning.Service.DiscussionService;
import com.elearning.Service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/discussion")
public class DiscussionController {
	@Autowired
	private DiscussionService discussionService;

	@Autowired
	UserService userService;

	@GetMapping
	public String listDiscussion(Model model) {
		List<Discussion> discussions = discussionService.findAll();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
		discussions.forEach(d -> d.setFormattedDate(d.getCreatedDate().format(formatter)));
		model.addAttribute("findDiscussion", discussions);
		return "discussions";
	}

	@GetMapping("/new")
	public String showNewDiscussionForm(Model model) {
		Discussion discussion = new Discussion();
		discussion.setId(0);
		model.addAttribute("discussion", discussion);
		model.addAttribute("users", userService.findAllUsers());
		return "discussion-form";
	}

//	The @AuthenticationPrincipal annotation is used to get the currently logged-in user.
	@PostMapping
	public String addDiscussion(@ModelAttribute @Valid Discussion discussion, BindingResult result,
			@AuthenticationPrincipal UserDetails currentUserDetails, Model model) {
		if (currentUserDetails == null) {
			model.addAttribute("errorMessage", "You must be logged in to participate in a discussion.");
			return "login";
		}
		User currentUser = userService.findByUsername(currentUserDetails.getUsername()).orElse(null);
		if (currentUser == null) {
			model.addAttribute("errorMessage", "Authenticated user not found.");
			return "login"; // Or show an appropriate error message
		}

		// Add the current user to the discussion
		discussion.addUser(currentUser);
		if (result.hasErrors()) {
			return "discussion-form";
		}
		discussionService.save(discussion);
		return "redirect:/discussion";
	}

	@GetMapping("/edit/{id}")
	public String editDiscussion(@PathVariable Long id, Model model) {
		Optional<Discussion> discussion1 = discussionService.findById(id);
		if (discussion1.isPresent()) {
			model.addAttribute("discussion", discussion1.get());
			return "discussion-form";
		}
		model.addAttribute("errorMessage", "Discussion not found.");
		return "redirect:/discussion";
	}

	@PostMapping("/update/{id}")
	public String updateDiscussion(@PathVariable Long id, @ModelAttribute Discussion discussion) {
		Optional<Discussion> existingDiscussion1 = discussionService.findById(id);
		if (existingDiscussion1.isPresent()) {
			Discussion existingDiscussion = existingDiscussion1.get();
			existingDiscussion.setTopic(discussion.getTopic());
			existingDiscussion.setContent(discussion.getContent());
			discussionService.save(existingDiscussion);
		}
		return "redirect:/discussion";
	}

	@GetMapping("/delete/{id}")
	public String deleteDiscussion(@PathVariable Long id) {
		discussionService.deleteById(id);
		return "redirect:/discussion";
	}

	@GetMapping("/view/{id}")
	public String viewDiscussion(@PathVariable Long id, Model model) {
		Optional<Discussion> discussionOpt = discussionService.findById(id);
		if (discussionOpt.isPresent()) {
			Discussion discussion = discussionOpt.get();
			discussion.setFormattedDate(discussion.getCreatedDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));

			// Eagerly fetch users to avoid LazyInitializationException
			discussion.getUsers().size();

			model.addAttribute("discussion", discussion);
			return "discussion-detail";
		}
		model.addAttribute("errorMessage", "Discussion not found.");
		return "redirect:/discussion";
	}

}
