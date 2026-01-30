package com.agency.LinkDomain.LinkUser;

public interface LinkUserService {
    boolean createLinkToUser(long idUser, long idLink);
    void deleteLinkToUser(long idUser, long idLink);
}
