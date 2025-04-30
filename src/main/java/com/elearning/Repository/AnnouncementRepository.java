package com.elearning.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.Entity.Announcement;

public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {

}
