package com.elearning.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.elearning.Entity.Course;
import com.elearning.Entity.Enrollment;
import com.elearning.Entity.User;
import com.elearning.Service.EnrollmentService;

import java.util.List;

@Controller
public class EnrollmentController {

	@Autowired
	private EnrollmentService enrollmentService;

	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR','STUDENT')")
	@GetMapping("/enrollments")
	public String viewEnrollments(Model model) {
		List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
		model.addAttribute("enrollments", enrollments);
		return "enrollments";
	}

	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR','STUDENT')")
	@GetMapping("/addEnrollmentForm")
	public String addEnrollmentForm(Model model) {
		List<User> users = enrollmentService.getAllUsers();
		List<Course> courses = enrollmentService.getAllCourses();
		model.addAttribute("users", users);
		model.addAttribute("courses", courses);
		return "addEnrollment";
	}

	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR','STUDENT')")
	@PostMapping("/enrollUser")
	public String enrollUser(@RequestParam Long userId, @RequestParam Long courseId) {
		enrollmentService.enrollUserInCourse(userId, courseId);
		return "redirect:/enrollments";
	}

	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
	@PostMapping("/updateEnrollmentStatus")
	public String updateEnrollmentStatus(@RequestParam Long enrollmentId, @RequestParam String status) {
		enrollmentService.updateEnrollmentStatus(enrollmentId, status);
		return "redirect:/enrollments";
	}

	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
	@PostMapping("/deleteEnrollment")
	public String deleteEnrollment(@RequestParam Long enrollmentId) {
		enrollmentService.deleteEnrollment(enrollmentId);
		return "redirect:/enrollments";
	}
}
