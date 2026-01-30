package com.agency.LinkDomain.Category;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.agency.LinkDomain.Link.LinkEntity;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    // aquí puedes agregar métodos personalizados si quieres
    @Query(value = """
        SELECT
            tc.id_category,
            tc.category_name,
            tc.status
        FROM public.t_link_user tlu
        INNER JOIN public.t_link tl ON tl.id_link = tlu.id_link
        INNER JOIN public.t_category tc ON tl.id_category = tc.id_category
        WHERE tlu.id_user = :idUsuario
        """, nativeQuery = true)
    List<Category> findAllCategoryToOneUser(@Param("idUsuario") Long idUsuario);


}
