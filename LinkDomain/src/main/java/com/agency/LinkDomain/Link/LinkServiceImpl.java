package com.agency.LinkDomain.Link;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agency.LinkDomain.Category.Category;
import com.agency.LinkDomain.Category.CategoryService;
import com.agency.LinkDomain.Link.Dto.LinkDto;
import com.agency.LinkDomain.LinkUser.LinkUserRepository;
import com.agency.LinkDomain.LinkUser.LinkUserService;
import com.agency.LinkDomain.User.*;

import io.swagger.v3.oas.models.links.Link;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class LinkServiceImpl implements LinkService {

    private final LinkRepository linkRepository;
    private final LinkUtils linkUtils;
    private final CategoryService categoryService;
    private final UserService userService;

    @Transactional
    @Override
    public Boolean save(LinkDto linkDto) {
        Category category = categoryService.getCategoryByIdEntity(linkDto.getIdCategory());
        if (category == null) {
            throw new RuntimeException("No se encontró la categoría con id: " + linkDto.getIdCategory());
        }

        LinkEntity newLink = new LinkEntity();
        newLink.setLinkName(linkDto.getLinkName());
        newLink.setObs(linkDto.getObs());
        newLink.setUrl(linkDto.getUrl());
        newLink.setCategory(category);
        newLink.setLinkUserName(linkDto.getLinkUserName());
        newLink.setLinkPassword(linkDto.getLinkPassword());

        linkRepository.save(newLink);
        return true;
    }


    @Transactional(readOnly = true)
    @Override
    public LinkDto getLinkById(long idLink) {
        return linkRepository.findById(idLink)
                .map(linkUtils::convertLinkDto)
                .orElseThrow(() -> new EntityNotFoundException("Link no encontrado con id: " + idLink));
    }

    @Transactional(readOnly = true)
    @Override
    public LinkEntity getLinkByIdEntity(long idLink) {
        return linkRepository.findById(idLink)
                .orElseThrow(() -> new RuntimeException("Link no encontrado por el id: " + idLink));
    }

    @Transactional
    @Override
    public Boolean updateLinkAndCategory(LinkDto linkDto) {
        try {
            Category category = categoryService.getCategoryByIdEntity(linkDto.getIdCategory());
            if (category == null) {
                throw new RuntimeException("Error al obtener la categoría con id: " + linkDto.getIdCategory());
            }

            LinkEntity existingLink = linkRepository.findById(linkDto.getIdLink()).orElse(null);
            if (existingLink == null) {
                throw new RuntimeException("No se encontró el link con id: " + linkDto.getIdLink());
            }

            // Actualizar los campos
            existingLink.setLinkName(linkDto.getLinkName());
            existingLink.setObs(linkDto.getObs());
            existingLink.setUrl(linkDto.getUrl());
            existingLink.setCategory(category);
            existingLink.setLinkUserName(linkDto.getLinkUserName());
            existingLink.setLinkPassword(linkDto.getLinkPassword());

            linkRepository.save(existingLink);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar el link: " + e.getMessage(), e);
        }
    }
    
    @Transactional
    @Override
    public Boolean updateLink(LinkDto linkDto) {
        try {
            LinkEntity existingLink = linkRepository.findById(linkDto.getIdLink()).orElse(null);
            if (existingLink == null) {
                throw new RuntimeException("No se encontró el link con id: " + linkDto.getIdLink());
            }

            // Actualizar los campos
            existingLink.setLinkName(linkDto.getLinkName());
            existingLink.setObs(linkDto.getObs());
            existingLink.setUrl(linkDto.getUrl());
            existingLink.setLinkUserName(linkDto.getLinkUserName());
            existingLink.setLinkPassword(linkDto.getLinkPassword());

            linkRepository.save(existingLink);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar el link: " + e.getMessage(), e);
        }
    }
    @Transactional
    @Override
    public List<LinkDto> getAllLinkToOneUser(long idUser, long idCategory){
        UserEntity user = userService.getUserByIdUser(idUser);
        if (user == null) {
                throw new RuntimeException("Error al obtener el usuario con id: " + idUser);
            }

        List<LinkEntity> listLink = linkRepository.findAllLinkToOneUser(idUser, idCategory);
        if(listLink.isEmpty()){
            throw new RuntimeException("No se encontraron registros de links en la base de datos.");
        }
        return linkUtils.convertListLinkDto(listLink);
    }
    @Transactional
    @Override
    public List<LinkDto> getAllLinkToAdmin(long idUser, long idCategory){
        UserEntity user = userService.getUserByIdUser(idUser);
        if (user == null) {
                throw new RuntimeException("Error al obtener el usuario con id: " + idUser);
            }
        if(user.getRoles().stream().noneMatch(role -> role.getName().equals("ADMIN"))){
            throw new RuntimeException("El usuario con id: " + idUser + " no tiene permisos de administrador.");
        }

        List<LinkEntity> listLink = linkRepository.findAllLinkToAdmin(idUser, idCategory);
        if(listLink.isEmpty()){
            throw new RuntimeException("No se encontraron registros de links en la base de datos.");
        }
        return linkUtils.convertListLinkDto(listLink);
    }
    
}

