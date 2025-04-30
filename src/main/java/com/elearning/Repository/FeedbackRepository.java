package com.elearning.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.elearning.Entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByCourseId(Long courseId);
}
