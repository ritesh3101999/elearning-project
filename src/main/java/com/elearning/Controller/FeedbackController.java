package com.elearning.Controller;

import java.security.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.elearning.Entity.Course;
import com.elearning.Entity.Feedback;
import com.elearning.Entity.User;
import com.elearning.Service.CourseService;
import com.elearning.Service.FeedbackService;
import com.elearning.Service.UserService;

@Controller
@RequestMapping("/feedback")
public class FeedbackController {

	@Autowired
	private FeedbackService feedbackService;

	@Autowired
	private CourseService courseService;

	@Autowired
	private UserService userService;

	// View all feedback
	@GetMapping
	public String viewAllFeedback(Model model) {
		model.addAttribute("feedbacks", feedbackService.findAll());
		return "feedback-list";
	}

	// View feedback for a specific course
	@GetMapping("/course/{courseId}")
	public String viewFeedbackByCourse(@PathVariable Long courseId, Model model) {
		Course course = courseService.findById(courseId);
		if (course == null) {
			model.addAttribute("errorMessage", "Course not found!");
			return "error";
		}
		model.addAttribute("course", course);
		model.addAttribute("feedbacks", feedbackService.findByCourseId(courseId));
		return "feedback-list";
	}

	@GetMapping("/new")
	public String showFeedbackForm(@RequestParam(required = false) Long courseId, Model model) {
		if (courseId == null) {
			model.addAttribute("courses", courseService.findAll());
			model.addAttribute("feedback", new Feedback());
			return "feedback-form"; // Stay on the same form page with all courses
		}

		Course course = courseService.findById(courseId);
		if (course == null) {
			model.addAttribute("errorMessage", "Course not found!");
			model.addAttribute("courses", courseService.findAll());
			model.addAttribute("feedback", new Feedback());
			return "feedback-form"; // Stay on the same form page with error message
		}

		Feedback feedback = new Feedback();
		feedback.setCourse(course); // Set the selected course
		model.addAttribute("feedback", feedback); // Pass the feedback object to the model
		return "feedback-form"; // Show the feedback form template with the valid course
	}

	@PostMapping
	public String saveFeedback(@ModelAttribute Feedback feedback, Principal principal, Model model,
			RedirectAttributes redirectAttributes) {
		if (feedback.getCourse() == null) {
			model.addAttribute("errorMessage", "Course is required for feedback.");
			model.addAttribute("courses", courseService.findAll()); // Load courses for selection
			return "feedback-form"; // Stay on the same form page with error message
		}
		if (feedback.getRating() == 0) {
			model.addAttribute("errorMessage", "Rating cannot be empty!.Please select a rating.");
			return "feedback-form";
		}
		User user = userService.findByUsername(principal.getName())
				.orElseThrow(() -> new IllegalArgumentException("User not found: " + principal.getName()));
		feedback.setUser(user);

		feedbackService.save(feedback);
		redirectAttributes.addFlashAttribute("successMessage", "Feedback submitted successfully!");
		return "redirect:/feedback";
	}

	@GetMapping("/delete/{feedbackId}")
	public String deleteFeedback(@PathVariable Long feedbackId, Model model, RedirectAttributes redirectAttributes) {
		feedbackService.deleteById(feedbackId);
		redirectAttributes.addFlashAttribute("successMessage", "Feedback deleted successfully!");
		feedbackService.findAll();
		return "redirect:/feedback";
	}
}
