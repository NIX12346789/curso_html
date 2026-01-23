package com.agency.LinkDomain.Link;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LinkRepository extends JpaRepository<LinkEntity, Long> {
    @Query(value = """
    SELECT 
        tl.id_link, tl.link_name, tl.obs, tl.url, 
        tl.id_category, tl.link_user_name, NULL AS link_password
    FROM public.t_link_user AS tlu
    INNER JOIN public.t_link AS tl ON tl.id_link = tlu.id_link
    WHERE tlu.id_user = :idUsuario
    """, nativeQuery = true)
    List<LinkEntity> findAllLinkToOneUser(@Param("idUsuario") Long idUsuario);
        
}