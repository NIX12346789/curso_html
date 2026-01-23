package com.agency.LinkDomain.LinkUser;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agency.LinkDomain.Category.Category;
import com.agency.LinkDomain.Link.Dto.LinkDto;
import com.agency.LinkDomain.User.*;
import com.agency.LinkDomain.Link.*;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class LinkUserServiceImpl implements LinkUserService{

    private final LinkUserRepository linkUserRepository;
    private final UserService userService;
    private final LinkService linkService;
    
    @Transactional
    @Override
    public LinkUser save(LinkUser linkUser){
        try {
            linkUser = linkUserRepository.save(linkUser);
            return linkUser;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    @Transactional
    @Override
    public boolean createLinkToUser(long idUser, long idLink)
    {
        try {
            UserEntity user = userService.getUserByIdUser(idUser);
            if(user == null)
            {
                throw new RuntimeException("Error al obtener usuario con id: " + idUser);
            }
            LinkEntity link = linkService.getLinkByIdEntity(idLink);
            if(link == null)
            {
                throw new RuntimeException("Error al obtener link con id: " + idLink);
            }
            LinkUser newLinkUser = new LinkUser();
            newLinkUser.setLink(link);
            newLinkUser.setUser(user);
            linkUserRepository.save(newLinkUser);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error al asignar link: " + e.getMessage(), e);
        }
    }
    


}

    
