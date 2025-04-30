package com.elearning.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.elearning.Entity.Certificate;
import com.elearning.Service.CertificateService;
import com.elearning.Service.UserService;
import com.elearning.Service.CourseService;
import com.elearning.Entity.User;
import com.elearning.Entity.Course;
import java.security.Principal;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/certificates")
public class CertificateController {

    @Autowired
    private CertificateService certificateService;

    @Autowired
    private UserService userService;

    @Autowired
    private CourseService courseService;

    @GetMapping
    public String viewCertificates(Model model, Principal principal) {
        Optional<User> optionalUser = userService.findByUsername(principal.getName());
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            List<Certificate> certificates = certificateService.findCertificatesByUserId(user.getId());
            model.addAttribute("certificates", certificates);
        }
        return "certificates";
    }
  
    @GetMapping("/generate")
    public String showCertificateGenerationForm(Model model) {
    	model.addAttribute("user",userService.findAllUsers());
    	model.addAttribute("courses",courseService.findAll());
    	return "certificate-generate";
    }

    @PostMapping("/generate")
    public String generateCertificate(@RequestParam Long userId,@RequestParam Long courseId,Model model) {
    	Optional<User> optionalUser=userService.findById(userId);
    	Optional<Course> optionalCourse=courseService.findByIdCertificate(courseId);
    	if(optionalUser.isPresent() && optionalCourse.isPresent()) {
    		User user=optionalUser.get();
    		Course course=optionalCourse.get();
    		Certificate certificate=new Certificate();
    		certificate.setUser(user);
    		certificate.setCourse(course);
    		certificateService.issueCertificate(certificate);
    		model.addAttribute("successMessage","Certificate generated successfully!");
    	}else{
    		model.addAttribute("errorMessage","Invalid user or course selection.");
    	}
    	return "redirect:/certificates";
    }
    
    @GetMapping("/view")
    public String viewCertificate(@RequestParam Long certificateId, Model model) {
        List<Certificate> certificates = certificateService.findCertificateById(certificateId);
        if(!certificates.isEmpty()) {
        	Certificate certificate=certificates.get(0);//Get the first certificate
        	model.addAttribute("userName", certificate.getUser().getName());
            model.addAttribute("courseTitle", certificate.getCourse().getTitle());
            model.addAttribute("certificateCode", certificate.getCertificateCode().toString());
            model.addAttribute("expiryDate", certificate.getExpirationDate().toString());
            model.addAttribute("issueDate", certificate.getIssueDate().toString());
        }
        return "certificate-view";
    }
}