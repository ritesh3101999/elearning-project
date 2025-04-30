package com.elearning.Controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.elearning.Entity.Lesson;
import com.elearning.Service.LessonService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LessonController {
	@Autowired
	private LessonService lessonService;

	@GetMapping("/lesson")
	public String viewLesson(Model model) {
		List<Lesson> lessons = lessonService.getAllLessons();
		model.addAttribute("lessonModelName", lessons);
		return "lessons";
	}

	@GetMapping("/getLesson")
	public String addLessonForm() {
		return "addLesson";
	}

//	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
	@PostMapping("/addLesson")
	public String addLesson(@RequestParam String title, @RequestParam String description) {
		Lesson lesson = new Lesson();
		lesson.setDescription(description);
		lesson.setTitle(title);
		lessonService.saveLesson(lesson);
		return "redirect:/lesson";
	}

	@PostMapping("/deleteLesson/{id}")
	public String deleteLesson(@PathVariable Long id) {
		lessonService.deleteLesson(id);
		return "redirect:/lesson";
	}

	@GetMapping("/editLesson/{id}")
	public String editLesson(@PathVariable Long id, Model model) {
		Optional<Lesson> lessonOpt = lessonService.lesonFindById(id);
		if (lessonOpt.isEmpty()) {
			String errorMessage = "Lesson Id: " + id + " is not found in Database ";
			System.out.println(errorMessage);
			model.addAttribute("errorMessage", errorMessage);
			return "courses";
		}
		model.addAttribute("lesson", lessonOpt.get()); // Add the actual Lesson object to the model
		return "addLesson";
	}

	@PostMapping("/updateLesson/{id}")
	public String updateLesson(@PathVariable Long id, @RequestParam String title, @RequestParam String description) {
		Optional<Lesson> lessonOpt = lessonService.lesonFindById(id);
		if (lessonOpt.isPresent()) {
			Lesson lesson = lessonOpt.get();
			lesson.setTitle(title);
			lesson.setDescription(description);
			lessonService.saveLesson(lesson);
		}
		return "redirect:/lesson";
	}

	@GetMapping("/lesson/{id}")
	public String viewFeedbackByCourse(@PathVariable Long id, Model model) {
		Optional<Lesson> lessonOpt = lessonService.lesonFindById(id);
		if (lessonOpt.isEmpty()) {
			model.addAttribute("error", "Lesson not found!");
			return "error";
		}
		// upwrapping the Optional before adding to the model
		Lesson lesson = lessonOpt.get();
		model.addAttribute("lessonModelName", lesson);
		return "lessons";
	}
}
