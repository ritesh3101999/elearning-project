package com.elearning.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.Entity.Quiz;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
	Optional<Quiz> findByTitle(String title);

}
