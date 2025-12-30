package com.agency.UserDomain.User;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agency.UserDomain.Shared.UsuarioSecurityConfig;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Transactional
    @Override
    public UserEntity save(UserEntity user) {
        try {
            user = userRepository.save(user);
            return user;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Transactional
    public UserEntity saveUser(UserEntity request) {
        try {
            String passwordEncode = UsuarioSecurityConfig.encode(request.getPassword());
            request.setPassword(passwordEncode);
            UserEntity objectResponse = userRepository.save(request);
            return objectResponse;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
