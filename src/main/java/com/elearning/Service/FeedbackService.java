package com.elearning.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.elearning.Entity.Feedback;
import com.elearning.Repository.FeedbackRepository;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public List<Feedback> findByCourseId(Long courseId) {
        return feedbackRepository.findByCourseId(courseId);
    }

    public Feedback save(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> findAll() {
        return feedbackRepository.findAll();
    }

    public void deleteById(Long feedbackId) {
        feedbackRepository.deleteById(feedbackId);
    }
}
