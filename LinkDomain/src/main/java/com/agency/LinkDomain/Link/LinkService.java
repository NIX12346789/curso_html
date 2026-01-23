package com.agency.LinkDomain.Link;

import java.util.List;

import com.agency.LinkDomain.Link.Dto.LinkDto;

public interface LinkService{
    LinkEntity save(LinkDto linkDto);
    LinkDto getLinkById(long idLink);
    LinkEntity getLinkByIdEntity(long idLink);
    Boolean updateLink(LinkDto link);
    List<LinkDto> getAllLinkToOneUser(long idUser);
}