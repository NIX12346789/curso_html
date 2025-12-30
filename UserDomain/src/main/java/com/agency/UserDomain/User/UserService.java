package com.agency.UserDomain.User;

public interface UserService{
    UserEntity save(UserEntity user);
    UserEntity saveUser(UserEntity request);
}
