package com.elearning.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.Entity.Material;

public interface MaterialRepository extends JpaRepository<Material, Long> {
	// new
	List<Material> findByCategory(String category);

	List<Material> findByTagsContaining(String tag);
	//end

}
