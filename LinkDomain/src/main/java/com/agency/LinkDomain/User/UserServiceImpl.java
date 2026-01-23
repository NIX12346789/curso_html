package com.agency.LinkDomain.User;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agency.LinkDomain.Link.LinkEntity;
import com.agency.LinkDomain.Shared.UsuarioSecurityConfig;
import com.agency.LinkDomain.User.UserEntity;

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
    @Transactional(readOnly = true)
    @Override
    public UserEntity getUserByIdUser(long idUser) {
        return userRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("User no encontrado por el id: " + idUser));
    }
}
