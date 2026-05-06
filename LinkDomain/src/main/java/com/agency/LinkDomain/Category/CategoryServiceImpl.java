package com.agency.LinkDomain.Category;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agency.LinkDomain.Category.Dto.CategoryDto;
import com.agency.LinkDomain.Link.LinkEntity;
import com.agency.LinkDomain.Link.Dto.LinkDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryUtils categoryUtils; // Inyectamos el utilitario como bean
    

    @Transactional
    @Override
    public boolean save(CategoryDto categoryDto) {
        try {
            categoryRepository.save(categoryUtils.convertCategoryDtoToEntity(categoryDto));
            return true;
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
    @Transactional
    @Override
    public Boolean deleteCategory(Long idCategory) {
        try {
            Category category = categoryRepository.findById(idCategory)
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id " + idCategory));

            categoryRepository.delete(category);
            return true;

        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar la categoría: " + e.getMessage(), e);
        }
    }
    
    
}
