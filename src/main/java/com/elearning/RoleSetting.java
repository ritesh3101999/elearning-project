package com.elearning;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.elearning.Entity.Role;
import com.elearning.Repository.RoleRepository;

@Component
public class RoleSetting implements CommandLineRunner {

	@Autowired
	private RoleRepository roleRepository;

	@Override
	public void run(String... args) throws Exception {
		if (roleRepository.findByName("USER").isEmpty()) {
			roleRepository.save(new Role("USER"));
		}
		if (roleRepository.findByName("ADMIN").isEmpty()) {
			roleRepository.save(new Role("ADMIN"));
		}
		if (roleRepository.findByName("INSTRUCTOR").isEmpty()) {
			roleRepository.save(new Role("INSTRUCTOR"));
		}
		if (roleRepository.findByName("STUDENT").isEmpty()) {
			roleRepository.save(new Role("STUDENT"));
		}

	}

}
