package com.elearning.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.elearning.Entity.Quiz;
import com.elearning.Service.CourseService;
import com.elearning.Service.QuizService;

@Controller
@RequestMapping("/quizzes")
public class QuizController {

	@Autowired
	private QuizService quizService;

	@Autowired
	private CourseService courseService;

	@GetMapping
	public String viewQuizzes(Model model) {
		List<Quiz> quizzes = quizService.getAllQuizzes();
		model.addAttribute("quizzes", quizzes);
		return "quiz-list";
	}

	@GetMapping("/new")
	public String showNewQuizForm(Model model) {
		model.addAttribute("quiz", new Quiz());
		model.addAttribute("courses", courseService.findAll());
		return "quiz-form";
	}

	@PostMapping
	public String saveQuiz(@ModelAttribute Quiz quiz) {
		quizService.saveQuiz(quiz);
		return "redirect:/quizzes";
	}

	@GetMapping("/delete/{id}")
	public String deleteQuiz(@PathVariable Long id) {
		quizService.deleteQuiz(id);
		return "redirect:/quizzes";
	}

	@GetMapping("/select")
	public String selectQuizPage(Model model) {
		if (quizService.getAllQuizzes() == null || quizService.getAllQuizzes().isEmpty()) {
			model.addAttribute("errorMessage", "No Quizzes found, Please first add new quizz.");
			return "question-list";
		} else {
			List<Quiz> quizzes = quizService.getAllQuizzes();
			model.addAttribute("quizzes", quizzes);
			return "quiz-select";
		}
	}

}
