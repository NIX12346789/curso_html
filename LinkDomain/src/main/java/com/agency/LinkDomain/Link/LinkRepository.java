package com.agency.LinkDomain.Link;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LinkRepository extends JpaRepository<LinkEntity, Long> {
    @Query(value = """
            SELECT
                tl.id_link, tl.link_name, tl.obs, tl.url, NULL AS link_password,
                tl.id_category, tl.link_user_name, tl.link_password, tc.category_name
            FROM public.t_link_user AS tlu
            INNER JOIN public.t_link AS tl ON tl.id_link = tlu.id_link
            INNER JOIN public.t_category as tc ON tl.id_category = tc.id_category
                WHERE tlu.id_user = :idUsuario and tc.id_category = :idCategory
                """, nativeQuery = true)
    List<LinkEntity> findAllLinkToOneUser(@Param("idUsuario") Long idUsuario, @Param("idCategory") Long idCategory);

    @Query(value = """
            SELECT
                tl.id_link, tl.link_name, tl.obs, tl.url, tl.link_password,
                tl.id_category, tl.link_user_name, tl.link_password, tc.category_name
            FROM public.t_link_user AS tlu
            INNER JOIN public.t_link AS tl ON tl.id_link = tlu.id_link
            INNER JOIN public.t_category as tc ON tl.id_category = tc.id_category
                WHERE tlu.id_user = :idUsuario and tc.id_category = :idCategory
                """, nativeQuery = true)
    List<LinkEntity> findAllLinkToAdmin(@Param("idUsuario") Long idUsuario, @Param("idCategory") Long idCategory);

}