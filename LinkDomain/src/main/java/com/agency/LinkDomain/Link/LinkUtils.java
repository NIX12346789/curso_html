package com.agency.LinkDomain.Link;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.agency.LinkDomain.Category.Category;
import com.agency.LinkDomain.Category.CategoryService;
import com.agency.LinkDomain.Link.Dto.LinkDto;

@Component
public class LinkUtils {

    private final CategoryService categoryService;

    @Autowired
    public LinkUtils(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // Entity → DTO
    public LinkDto convertLinkDto(LinkEntity link) {
        LinkDto response = new LinkDto();
        response.setIdLink(link.getIdLink());
        response.setLinkName(link.getLinkName());
        response.setUrl(link.getUrl());
        response.setObs(link.getObs());
        response.setIdCategory(link.getCategory().getIdCategory());
        response.setLinkUserName(link.getLinkUserName());
        response.setLinkPassword(link.getLinkPassword());
        return response;
    }

    // Lista de Entity → lista de DTO
    public List<LinkDto> convertListLinkDto(List<LinkEntity> listLink) {
        return listLink.stream()
                .map(this::convertLinkDto)
                .collect(Collectors.toList());
    }

    // DTO → Entity
    public LinkEntity convertLinkDtoToEntity(LinkDto linkDto) {
        LinkEntity link = new LinkEntity();

        // Obtenemos la categoría desde el servicio
        Category category = new Category();
        category.setIdCategory(linkDto.getIdCategory());
        // Asignamos los valores del DTO al Entity
        link.setIdLink(linkDto.getIdLink());
        link.setLinkName(linkDto.getLinkName());
        link.setUrl(linkDto.getUrl());
        link.setObs(linkDto.getObs());
        link.setCategory(category);
        link.setLinkUserName(linkDto.getLinkUserName());
        link.setLinkPassword(linkDto.getLinkPassword());

        return link;
    }
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    
}
