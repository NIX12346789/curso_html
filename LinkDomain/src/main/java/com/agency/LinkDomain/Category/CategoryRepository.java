package com.agency.LinkDomain.Category;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    // aquí puedes agregar métodos personalizados si quieres
}
