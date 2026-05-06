package com.agency.LinkDomain.Category;

import com.agency.LinkDomain.Category.Dto.CategoryDto;
import java.util.List;

public interface CategoryService {
    boolean save(CategoryDto categoryDto);
    CategoryDto getCategoryById(long idCategory);
    Category getCategoryByIdEntity(long idCategory);
    Boolean updateCategory(CategoryDto category);
    Boolean deleteCategory(Long idCategory);
}
