package com.agency.LinkDomain.Category;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.agency.LinkDomain.Link.LinkEntity;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    // aquí puedes agregar métodos personalizados si quieres
    
}
