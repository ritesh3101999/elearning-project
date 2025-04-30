package com.elearning.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.elearning.Entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
	List<Question> findByQuizId(Long quizId);
}
