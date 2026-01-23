package com.agency.LinkDomain.User;


public interface UserService{
    UserEntity save(UserEntity user);
    UserEntity saveUser(UserEntity request);
    public UserEntity getUserByIdUser(long idLink);
}
