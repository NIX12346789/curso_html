package com.agency.LinkDomain.User;


public interface UserService{
    Boolean save(UserEntity user);
    UserEntity saveUser(UserEntity request);
    public UserEntity getUserByIdUser(long idLink);
}
