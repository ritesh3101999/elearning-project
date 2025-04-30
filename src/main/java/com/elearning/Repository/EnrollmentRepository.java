package com.elearning.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elearning.Entity.Enrollment;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
	List<Enrollment> findByUserId(Long userId);
	List<Enrollment> findByCourseId(Long courseId);
}
