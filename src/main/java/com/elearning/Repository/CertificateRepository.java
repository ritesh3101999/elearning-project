package com.elearning.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elearning.Entity.Certificate;
import java.util.List;
import java.util.Optional;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
	List<Certificate> findByUserId(Long userId);

	// new (findByVerificationCode =VerificationCode will search in table)
	Optional<Certificate> findByVerificationCode(String verificationCode);

	List<Certificate> findCertificateById(Long Id);
}