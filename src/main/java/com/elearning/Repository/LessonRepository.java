package com.elearning.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elearning.Entity.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, Long> {

}
