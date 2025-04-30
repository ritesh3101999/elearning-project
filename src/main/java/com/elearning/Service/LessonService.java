package com.elearning.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.Entity.Lesson;
import com.elearning.Repository.LessonRepository;

@Service
public class LessonService {
	@Autowired
	private LessonRepository lessonRepository;

	public List<Lesson> getAllLessons() {
		return lessonRepository.findAll();
	}

	public void saveLesson(Lesson lesson) {
		lessonRepository.save(lesson);
	}

	public Optional<Lesson> lesonFindById(Long id) {
		return lessonRepository.findById(id);
	}

	public void deleteLesson(Long id) {
		lessonRepository.deleteById(id);
	}
}
