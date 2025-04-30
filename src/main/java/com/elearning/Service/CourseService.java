package com.elearning.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.elearning.Entity.Course;
import com.elearning.Repository.CourseRepository;

@Service
public class CourseService {

	@Autowired
	private CourseRepository courseRepository;

	public List<Course> findAll() {
		return courseRepository.findAll();
	}

	public Course save(Course course) {
		return courseRepository.save(course);
	}

	public Course findById(Long id) {
		return courseRepository.findById(id).orElse(null);
	}

	public void deleteById(Long id) {
		courseRepository.deleteById(id);
	}

	// This is connected to repository which perform multiple search
	public List<Course> searchCourses(String query) {
		String[] terms = query.split("\\s+");
		String term1 = terms.length > 0 ? terms[0] : null;
		String term2 = terms.length > 1 ? terms[1] : null;
		return courseRepository.searchCourses(term1, term2);
	}

	// This is only for certificate
	public Optional<Course> findByIdCertificate(Long id) {
		return courseRepository.findById(id);
	}

}
