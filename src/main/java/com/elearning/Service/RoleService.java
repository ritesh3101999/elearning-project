package com.elearning.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.elearning.Entity.Role;
import com.elearning.Repository.RoleRepository;

@Service
public class RoleService {
	@Autowired
	private RoleRepository roleRepository;

	public Role save(Role role) {
		return roleRepository.save(role);
	}

	public Optional<Role> findByName(String name) {
		return roleRepository.findByName(name);
	}

	public List<Role> findAll() {
		return roleRepository.findAll();
	}

}
