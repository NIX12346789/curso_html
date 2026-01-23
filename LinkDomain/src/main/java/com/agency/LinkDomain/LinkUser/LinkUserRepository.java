package com.agency.LinkDomain.LinkUser;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface LinkUserRepository extends JpaRepository<LinkUser, Long> {
        
    @Query(value = """
    SELECT * FROM public.t_link_user AS tlu
    WHERE tlu.id_link = :idLink;
    """, nativeQuery = true)
    List<LinkUser> ListLinkUserByIdLink(@Param("idLink") Long idLink);

}
