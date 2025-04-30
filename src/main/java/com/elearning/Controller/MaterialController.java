package com.elearning.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.elearning.Entity.Material;
import com.elearning.Service.MaterialService;

@Controller
@RequestMapping("/materials")
public class MaterialController {
	@Autowired
	private MaterialService materialService;

	@GetMapping
	public String home(Model model) {
		model.addAttribute("materials", materialService.getAllMaterials());
		return "materialhome";
	}

	@GetMapping("/add")
	public String showAddMaterialForm(Model model) {
		model.addAttribute("material", new Material());
		return "material-add";
	}

	@PostMapping("/add")
	public String addMaterial(@ModelAttribute Material material) {
		materialService.saveMaterial(material);
		return "redirect:/materials";
	}

	@GetMapping("/filter")
	public String filterMaterials(@RequestParam String category, Model model) {
		model.addAttribute("materials", materialService.getMaterialsByCategory(category));
		return "materialhome";
	}

	@GetMapping("/search")
	public String searchMaterials(@RequestParam String tag, Model model) {
		model.addAttribute("materials", materialService.searchMaterialsByTag(tag));
		return "materialhome";
	}

	@GetMapping("/delete/{id}")
	public String deleteMaterial(@PathVariable Long id) {
		materialService.deleteMaterialById(id);
		return "redirect:/materials";
	}
//	@PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
//	@PostMapping("/addMaterial")
//	public String addMaterial(@RequestParam String title, @RequestParam String type, @RequestParam String content) {
//		Material material = new Material();
//		material.setTitle(title);
//		material.setContent(content);
//		material.setType(type);
//		materialService.saveMaterial(material);
//		return "redirect:/materials";
//
//	}

}
