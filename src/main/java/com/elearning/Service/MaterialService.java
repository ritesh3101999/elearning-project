package com.elearning.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.Entity.Material;
import com.elearning.Repository.MaterialRepository;

@Service
public class MaterialService {

	@Autowired
	private MaterialRepository materialRepository;

	public List<Material> getAllMaterials() {
		return materialRepository.findAll();
	}

	public void saveMaterial(Material material) {
		materialRepository.save(material);
	}

	public List<Material> getMaterialsByCategory(String category) {
		return materialRepository.findByCategory(category);
	}

	public List<Material> searchMaterialsByTag(String tag) {
		return materialRepository.findByTagsContaining(tag);
	}

	public void deleteMaterialById(Long id) {
		materialRepository.deleteById(id);
	}

}
