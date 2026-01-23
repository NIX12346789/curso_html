package com.agency.LinkDomain.LinkUser;

public interface LinkUserService {
    LinkUser save(LinkUser linkUser);
    boolean createLinkToUser(long idUser, long idLink);
}
