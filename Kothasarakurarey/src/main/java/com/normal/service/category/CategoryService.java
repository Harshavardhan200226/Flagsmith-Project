package com.normal.service.category;

import java.util.List;

import org.hibernate.internal.util.Optional;
import org.springframework.stereotype.Service;

import com.normal.model.Category;
import com.normal.repository.CategoryRepository;

@Service
public class CategoryService implements ICategoryService{
	private final CategoryRepository categoryRepository;
	@Override
	public Category getCategoryById(Long id) {
		return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
	}
	@Override
	public Category getCategoryByName(String name) {
		return categoryRepository.findByName(name);
	}
	@Override
	public List<Category> getAllCategories(){
		return categoryRepository.findAll();
	}
	@Override
	public Category addCategory(Category category) {
		return Optional.of(category).filter(c -> !categoryRepository.existsByName(c.getName()))
			   .map(categoryRepository:: save)
			   .orElseThrow(() -> new AlreadyExistsException(category.getName()+" already exists"));
	}
	@Override
	public Category  updateCategory(Category category, Long id) {
		return Optional.ofNullable(getCategoryById()).map(oldCategory -> {
			oldCategory.setName(category.getName());
			return categoryRepository.save(oldCategory);
		}).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
	}
	@Override
	public void deleteRepository(Long id) {
		categoryRepository.findBtId(id)
			.ifPresentOrElse(categoryRepository ::delete, () ->{
				throw new ResourceNotFoundException("Category not found");
			});
	}
}
