package com.agency.LinkDomain.LinkUser;

public interface LinkUserService {
    boolean createLinkToUser(long idUser, long idLink);
    boolean deleteLinkToUser(long idUser, long idLink);
}
