package com.elearning.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.elearning.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

	@Query("SELECT c FROM Course c WHERE "
			+ "(:term1 IS NULL OR c.title LIKE %:term1% OR c.description LIKE %:term1%) AND"
			+ "(:term2 is NULL OR c.title LIKE %:term2% OR c.description LIKE %:term2%)")
	List<Course> searchCourses(@Param("term1") String term1, @Param("term2") String term2);
	
	//This is only used for Certificate
	public Optional<Course> findById(Long id);

}
