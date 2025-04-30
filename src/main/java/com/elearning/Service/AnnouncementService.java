package com.elearning.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.Entity.Announcement;
import com.elearning.Repository.AnnouncementRepository;

@Service
public class AnnouncementService {
	
	@Autowired
	AnnouncementRepository announcementRepository;
	
	public List<Announcement> findAll(){
		return announcementRepository.findAll();
	}
	
	public Announcement save(Announcement announcement) {
		return announcementRepository.save(announcement);
	}
	
	public void deleteById(Long id) {
		announcementRepository.deleteById(id);
	}

}
