package com.elearning.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.Entity.Question;
import com.elearning.Repository.QuestionRepository;

@Service
public class QuestionService {
	
	@Autowired
	private QuestionRepository questionRepository;
	
	public List<Question> getAllQuestions(){
		return questionRepository.findAll();
	}
	
	public Optional<Question> findQuestionById(Long id){
		return questionRepository.findById(id);
	}
	
	public Question saveQuestion(Question question) {
		return questionRepository.save(question);
	}
	
	public void deleteQuestion(Long id) {
		questionRepository.deleteById(id);
	}
	
	public List<Question> getAllQuestionsForQuiz(Long quizId){
		return questionRepository.findByQuizId(quizId);
	}

}
