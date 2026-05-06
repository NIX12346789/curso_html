package com.agency.LinkDomain.Link;

import java.util.List;

import com.agency.LinkDomain.Link.Dto.LinkDto;

public interface LinkService{
    Boolean save(LinkDto linkDto);
    LinkDto getLinkById(long idLink);
    LinkEntity getLinkByIdEntity(long idLink);
    Boolean updateLinkAndCategory(LinkDto linkDto);
    Boolean updateLink(LinkDto link);
    Boolean deleteLink(long idLink);

    //Listar link
    //List<LinkDto> getAllLinkToOneCatego
}