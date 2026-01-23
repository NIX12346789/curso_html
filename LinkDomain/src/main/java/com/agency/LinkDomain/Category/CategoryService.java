package com.agency.LinkDomain.Category;

import com.agency.LinkDomain.Category.Dto.CategoryDto;

public interface CategoryService {
    Category save(CategoryDto categoryDto);
    CategoryDto getCategoryById(long idCategory);
    Category getCategoryByIdEntity(long idCategory);
    Boolean updateCategory(CategoryDto category);
    
}
