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
    @Query(value = """
    SELECT COUNT(1) > 0
    FROM public.t_link_user tlu
    WHERE tlu.id_user = :idUser
      AND tlu.id_link = :idLink
    """, nativeQuery = true)
    boolean existsByUserAndLink(@Param("idUser") Long idUser,
                                @Param("idLink") Long idLink);
    @Query(value = """
    DELETE FROM public.t_link_user tlu
    WHERE tlu.id_user = :idUser
      AND tlu.id_link = :idLink
    """, nativeQuery = true)
    @Modifying
    void deleteByIdUserAndIdLink(@Param("idUser") Long idUser, @Param("idLink") Long idLink);

}
