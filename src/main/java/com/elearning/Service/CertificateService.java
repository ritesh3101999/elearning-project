package com.elearning.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.elearning.Entity.Certificate;
import com.elearning.Repository.CertificateRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepository certificateRepository;

    public Certificate issueCertificate(Certificate certificate) {
        certificate.setCertificateCode("CERT-" + System.currentTimeMillis());
        return certificateRepository.save(certificate);
    }

    public List<Certificate> findCertificatesByUserId(Long userId) {
        return certificateRepository.findByUserId(userId);
    }

    public void deleteCertificate(Long id) {
        certificateRepository.deleteById(id);
    }
    
    //new
    public Optional<Certificate> findByVerificationCode(String verficationCode){
    	return certificateRepository.findByVerificationCode(verficationCode);
    }
    
    public boolean isCertificateExpired(Certificate certificate) {
    	return LocalDate.now().isAfter(certificate.getExpirationDate());
    }
    
    public List<Certificate> findCertificateById(Long Id) {
        return certificateRepository.findCertificateById(Id);
    }
}