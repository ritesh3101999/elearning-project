package com.elearning.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.elearning.Entity.Announcement;
import com.elearning.Service.AnnouncementService;

@Controller
@RequestMapping("/announcements")
public class AnnouncementController {

	@Autowired
	AnnouncementService announcementService;

	@GetMapping
	public String listAnnouncements(Model model) {
		List<Announcement> announcements = announcementService.findAll();
		model.addAttribute("announcements", announcements);
		return "announcements";
	}

	@GetMapping("/new")
	public String showNewAnnouncementForm(Model model) {
		model.addAttribute("announcement", new Announcement());
		return "announcement-form";
	}

	@PostMapping
	public String saveAnnouncement(@ModelAttribute Announcement announcement) {
		announcementService.save(announcement);
		return "redirect:/announcements";
	}

	@GetMapping("/delete/{id}")
	public String deleteAnnouncement(@PathVariable long id) {
		announcementService.deleteById(id);
		return "redirect:/announcements";
	}

}
