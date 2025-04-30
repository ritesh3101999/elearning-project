package com.elearning.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.Entity.Course;
import com.elearning.Entity.Enrollment;
import com.elearning.Entity.User;
import com.elearning.Repository.CourseRepository;
import com.elearning.Repository.EnrollmentRepository;
import com.elearning.Repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class EnrollmentService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private EnrollmentRepository enrollmentRepository;

	@Transactional
	public void enrollUserInCourse(Long userId, Long courseId) {
		User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Invalid user ID"));
		Course course = courseRepository.findById(courseId)
				.orElseThrow(() -> new IllegalArgumentException("Invalid course ID"));

		Enrollment enrollment = new Enrollment(user, course, LocalDate.now(), "active");
		enrollmentRepository.save(enrollment);
	}

	public List<Enrollment> getAllEnrollments() {
		return enrollmentRepository.findAll();
	}

	public List<Enrollment> getEnrollmentsByUserId(Long userId) {
		return enrollmentRepository.findByUserId(userId);
	}

	public List<Enrollment> getEnrollmentsByCourseId(Long courseId) {
		return enrollmentRepository.findByCourseId(courseId);
	}

	@Transactional
	public void updateEnrollmentStatus(Long enrollmentId, String status) {
		Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
				.orElseThrow(() -> new IllegalArgumentException("Invalid enrollment ID"));
		enrollment.setStatus(status);
		enrollmentRepository.save(enrollment);
	}

	@Transactional
	public void deleteEnrollment(Long enrollmentId) {
		enrollmentRepository.deleteById(enrollmentId);
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public List<Course> getAllCourses() {
		return courseRepository.findAll();
	}
}
