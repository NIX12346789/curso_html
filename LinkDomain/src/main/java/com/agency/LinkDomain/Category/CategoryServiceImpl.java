package com.agency.LinkDomain.Category;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agency.LinkDomain.Category.Dto.CategoryDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryUtils categoryUtils; // Inyectamos el utilitario como bean

    @Transactional
    @Override
    public Category save(CategoryDto categoryDto) {
        try {
            return categoryRepository.save(categoryUtils.convertCategoryDtoToEntity(categoryDto));
        } catch (Exception e) {
            throw new RuntimeException("Error al guardar la categoría: " + e.getMessage(), e);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public CategoryDto getCategoryById(long idCategory) {
        return categoryRepository.findById(idCategory)
                .map(categoryUtils::convertCategoryDto) // usamos el bean inyectado
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada por el id " + idCategory));
    }

    @Transactional(readOnly = true)
    @Override
    public Category getCategoryByIdEntity(long idCategory) {
        return categoryRepository.findById(idCategory)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada por el id " + idCategory));
    }

    @Transactional
    @Override
    public Boolean updateCategory(CategoryDto category) {
        try {
            Category newCategory = categoryRepository.findById(category.getIdCategory())
                    .orElseThrow(() -> new RuntimeException("Error al obtener la categoría"));

            newCategory.setCategoryName(category.getCategoryName());
            newCategory.setStatus(category.getStatus());
            categoryRepository.save(newCategory);

            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar la categoría: " + e.getMessage(), e);
        }
    }
}
