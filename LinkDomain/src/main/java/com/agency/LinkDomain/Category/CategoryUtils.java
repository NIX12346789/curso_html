package com.agency.LinkDomain.Category;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.agency.LinkDomain.Category.Dto.CategoryDto;

@Component
public class CategoryUtils {

    // Entity → DTO
    public CategoryDto convertCategoryDto(Category category) {
        CategoryDto response = new CategoryDto();
        response.setIdCategory(category.getIdCategory());
        response.setCategoryName(category.getCategoryName());
        response.setStatus(category.getStatus());
        return response;
    }

    // Lista de Entity → lista de DTO
    public List<CategoryDto> convertListCategoryDto(List<Category> listCategory) {
        return listCategory.stream()
                .map(this::convertCategoryDto)
                .collect(Collectors.toList());
    }

    // DTO → Entity
    public Category convertCategoryDtoToEntity(CategoryDto categoryDto) {
        Category category = new Category();
        category.setIdCategory(categoryDto.getIdCategory());
        category.setCategoryName(categoryDto.getCategoryName());
        category.setStatus(categoryDto.getStatus());
        return category;
    }
}
