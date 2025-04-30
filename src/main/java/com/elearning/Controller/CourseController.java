package com.elearning.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.elearning.Entity.Course;
import com.elearning.Service.CourseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/courses")
public class CourseController {

	@Autowired
	private CourseService courseService;

	@GetMapping
	public String listCourses(Model model) {
		List<Course> courses = courseService.findAll();
		model.addAttribute("courses", courses);
		return "courses";
	}

	@GetMapping("/searchFilter")
	public String searchCourses(@RequestParam String query, Model model) {
		List<Course> courses = courseService.searchCourses(query);
		model.addAttribute("courses", courses);
		if (courses.isEmpty()) {
			model.addAttribute("errorMessage", "No courses found matching your search criteria.");
		}
		return "courses";
	}

	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
	@GetMapping("/new")
	public String showNewCourseForm(Model model) {
		model.addAttribute("course", new Course()); // Empty object for new course
		return "course-form";
	}

	@PostMapping
	public String saveCourse(@ModelAttribute Course course, RedirectAttributes redirectAttributes) {
		if (course.getId() == null) {
			courseService.save(course);
			redirectAttributes.addFlashAttribute("successMessage", "Course added successfully!");
		} else {
			Course existingCourse = courseService.findById(course.getId());
			if (existingCourse != null) {
				courseService.save(course);
				redirectAttributes.addFlashAttribute("successMessage", "Course updated successfully!");
			} else {
				redirectAttributes.addFlashAttribute("errorMessage", "Course ID: " + course.getId() + "not found");
			}
		}
		return "redirect:/courses";
	}

//	@PreAuthorize("hasRole('ADMIN')")
	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
	@GetMapping("/delete/{id}")
	public String deleteCourse(@PathVariable long id) {
		courseService.deleteById(id);
		return "redirect:/courses";
	}

	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
	@GetMapping("/edit/{id}")
	public String editCourse(@PathVariable long id, Model model) {
		Course course = courseService.findById(id);
		if (course == null) {
			String errorMessage = "Course Id: " + id + " is not found in Database ";
			System.out.println(errorMessage); // This still logs to the console
			model.addAttribute("errorMessage", errorMessage); // Add the message to the model
			return "courses"; // Return to a view where the message can be displayed
		}
		model.addAttribute("course", course); // Add the course to the model
		return "course-form"; // Show the form for editing
	}

}
