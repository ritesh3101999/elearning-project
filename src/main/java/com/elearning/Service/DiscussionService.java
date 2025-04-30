package com.elearning.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.Entity.Discussion;
import com.elearning.Repository.DiscussionRepository;

@Service
public class DiscussionService {

	@Autowired
	DiscussionRepository discussionRepository;

	public List<Discussion> findAll() {
		return discussionRepository.findAll();
	}

	public Discussion save(Discussion discussion) {
		// Ensure users and courses are populated before saving
		if (!discussion.getUsers().isEmpty()) {
			discussion.getUsers().forEach(user -> System.out.println("User ID: " + user.getId()));
		}
		return discussionRepository.save(discussion);
	}

	public void deleteById(Long id) {
		discussionRepository.deleteById(id);
	}

	public Optional<Discussion> findById(Long id) {
		return discussionRepository.findById(id);
	}
}
