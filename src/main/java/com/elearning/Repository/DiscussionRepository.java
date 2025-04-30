package com.elearning.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.Entity.Discussion;

public interface DiscussionRepository extends JpaRepository<Discussion, Long> {

}
