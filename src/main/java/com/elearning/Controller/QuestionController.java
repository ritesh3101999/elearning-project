package com.elearning.Controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.elearning.Entity.Question;
import com.elearning.Entity.Quiz;
import com.elearning.Service.QuestionService;
import com.elearning.Service.QuizService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/questions")
public class QuestionController {

	@Autowired
	private QuestionService questionService;

	@Autowired
	private QuizService quizService;

	@GetMapping
	public String viewAllQuestions(Model model) {
		List<Question> question = questionService.getAllQuestions();
		model.addAttribute("questions", question);
		return "question-list";
	}

	// Save a new question (POST /questions)
	@PostMapping
	public String saveQuestion(@ModelAttribute @Valid Question question, BindingResult result, Model model) {
		if (result.hasErrors()) {
			model.addAttribute("quizId", question.getQuiz().getId());
			return "question-form";
		}
		questionService.saveQuestion(question);
		return "redirect:/questions/" + question.getQuiz().getId();
	}

	@GetMapping("/delete/{id}")
	public String deleteQuestion(@PathVariable Long id) {
		questionService.deleteQuestion(id);
		return "redirect:/questions";
	}

	@GetMapping("/attempt/{quizId}")
	public String startQuizAttempt(@PathVariable Long quizId, Model model, RedirectAttributes redirectAttributes) {
		Quiz quiz = quizService.findQuizById(quizId)
				.orElseThrow(() -> new RuntimeException("Quiz not found with ID: " + quizId));
		if (quiz.getQuestions().isEmpty()) {
			redirectAttributes.addFlashAttribute("errorMessage", "No Questions found for selected quiz.");
			return "redirect:/questions/" + quizId;
		} else {
			model.addAttribute("quiz", quiz);
			model.addAttribute("questions", quiz.getQuestions());
			return "quiz-attempt";
		}
	}

	@GetMapping("/{quizId}")
	public String quizIdFiller(@PathVariable Long quizId, Model model) {
		List<Question> questions = questionService.getAllQuestionsForQuiz(quizId);
		model.addAttribute("questions", questions);
		model.addAttribute("quizId", quizId);
		return "question-list";
	}

	@PostMapping("/submit")
	public String submitQuiz(@RequestParam Long quizId, @RequestParam Map<String, String> allParams, Model model) {

		Quiz quiz = quizService.findQuizById(quizId)
				.orElseThrow(() -> new RuntimeException("Quiz not found with ID: " + quizId));

		int score = 0;
		int totalQuestions = quiz.getQuestions().size();

		for (Question question : quiz.getQuestions()) {
			String selectedOption = allParams.get("answer_" + question.getId());
			if (question.getCorrectOption().equalsIgnoreCase(selectedOption)) {
				score++;
			}
		}

		model.addAttribute("score", score);
		model.addAttribute("totalQuestions", totalQuestions);
		model.addAttribute("quizTitle", quiz.getTitle());

		return "quiz-result";
	}

	@GetMapping("/quiz/{quizId}")
	public String viewQuestionsForQuiz(@PathVariable Long quizId, Model model) {
		List<Question> questions = questionService.getAllQuestionsForQuiz(quizId);
		model.addAttribute("questions", questions);
		model.addAttribute("quizId", quizId);
		if (questions == null || questions.isEmpty()) {
			model.addAttribute("errorMessage",
					"No Questions found for Quiz: -> " + quizService.findQuizTitleById(quizId));
		}
		return "question-list";
	}

	@GetMapping("/new/{quizId}")
	public String showNewQuestionForm(@PathVariable Long quizId, Model model) {
		Question question = new Question();
		// Assuming Quiz has a constructor that accepts an ID
		question.setQuiz(new Quiz(quizId));
		model.addAttribute("question", question);
		return "question-form";
	}

	@PostMapping("/new")
	public String addNewQuestion(@ModelAttribute Question question) {
		questionService.saveQuestion(question);
		return "redirect:/questions/quiz/" + question.getQuiz().getId();
	}

}
