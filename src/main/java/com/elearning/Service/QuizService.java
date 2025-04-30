package com.elearning.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.Entity.Quiz;
import com.elearning.Repository.QuizRepository;

@Service
public class QuizService {

	@Autowired
	private QuizRepository quizRepository;

	public List<Quiz> getAllQuizzes() {
		return quizRepository.findAll();
	}

	public Optional<Quiz> findQuizById(Long id) {
		return quizRepository.findById(id);
	}

	public Quiz saveQuiz(Quiz quiz) {
		return quizRepository.save(quiz);
	}

	public void deleteQuiz(Long id) {
		quizRepository.deleteById(id);
	}

	public String findQuizTitleById(Long id) {
		Optional<Quiz> quizOptional = quizRepository.findById(id);
		if (quizOptional.isPresent()) {
			return quizOptional.get().getTitle();
		} else {
			throw new RuntimeException("Quiz not found with ID: " + id);
		}
	}

}
