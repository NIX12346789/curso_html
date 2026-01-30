package com.agency.LinkDomain.Category;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agency.LinkDomain.Category.Dto.CategoryDto;
import com.agency.LinkDomain.Link.Dto.LinkDto;
import com.agency.LinkDomain.Middlewares.Codes;
import com.agency.LinkDomain.Middlewares.Messages;
import com.agency.LinkDomain.Middlewares.ResponseUtils;

import lombok.RequiredArgsConstructor;
@CrossOrigin(origins = "http://localhost:8082")
@RestController
@RequestMapping("api/v1/category")
@RequiredArgsConstructor
public class CategoryController {
    
    private final CategoryService categoryService;

    private final Codes codes = new Codes();      
    private final Messages messages = new Messages(); 

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody CategoryDto categoryDto) {
        try {
            boolean res = categoryService.save(categoryDto);
            return ResponseUtils.success(codes.created(), messages.created(), res);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + ": " + e.getMessage());
        }
    }

    @GetMapping("/get/category/by/id/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        try {
            CategoryDto category = categoryService.getCategoryById(id);
            return ResponseUtils.success(codes.ok(), messages.ok(), category);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + ": " + e.getMessage());
        }
    }

    @PutMapping("/update/category")
    public ResponseEntity<?> updateCategory(@RequestBody CategoryDto categoryDto) {
        try {
            Boolean res = categoryService.updateCategory(categoryDto);
            return ResponseUtils.success(codes.ok(), messages.updated(), res);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + ": " + e.getMessage());
        }
    }
    @GetMapping("/get/all/category/to/one/user/{idUser}")
    public ResponseEntity<?> getAllCategoryToOneUser(@PathVariable Long idUser) {
        try {
            List<CategoryDto> listCategory = categoryService.getAllCategoryToOneUser(idUser);
            return ResponseUtils.success(codes.ok(), messages.ok(), listCategory);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + ": " + e.getMessage());
        }
    }
    @GetMapping("/get/all/category")
    public ResponseEntity<?> getAllCategory() {
        try {
            List<CategoryDto> listCategory = categoryService.getAllCategory();
            return ResponseUtils.success(codes.ok(), messages.ok(), listCategory);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + ": " + e.getMessage());
        }
    }
}
