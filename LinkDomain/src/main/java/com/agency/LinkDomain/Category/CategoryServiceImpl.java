package com.agency.LinkDomain.Category;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agency.LinkDomain.Category.Dto.CategoryDto;
import com.agency.LinkDomain.Link.LinkEntity;
import com.agency.LinkDomain.Link.Dto.LinkDto;
import com.agency.LinkDomain.User.UserEntity;
import com.agency.LinkDomain.User.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryUtils categoryUtils; // Inyectamos el utilitario como bean
    private final UserService userService;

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
    public List<CategoryDto> getAllCategory(){
        List<Category> listCategories = categoryRepository.findAll();
        if(!listCategories.isEmpty()){
             throw new RuntimeException("No se encontraron registros de categorías en la base de datos.");
        }
        return categoryUtils.convertListCategoryDto(listCategories);
    }
    @Transactional
    @Override
    public List<CategoryDto> getAllCategoryToOneUser(long idUser){
        UserEntity user = userService.getUserByIdUser(idUser);
        if (user == null) {
                throw new RuntimeException("Error al obtener el usuario con id: " + idUser);
            }

        List<Category> listCategories = categoryRepository.findAllCategoryToOneUser(idUser);
        if(listCategories.isEmpty()){
            throw new RuntimeException("No se encontraron registros de categorías en la base de datos.");
        }
        return categoryUtils.convertListCategoryDto(listCategories);
    }
}
