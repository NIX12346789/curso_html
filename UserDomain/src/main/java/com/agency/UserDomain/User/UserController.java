package com.agency.UserDomain.User;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agency.UserDomain.Middlewares.Codes;
import com.agency.UserDomain.Middlewares.Messages;
import com.agency.UserDomain.Middlewares.ResponseUtils;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("api/v1/user")
@RequiredArgsConstructor
public class UserController {
    
    private final UserService userService;

    Codes codes = new Codes();
    Messages messages = new Messages();
    ResponseUtils response = new ResponseUtils();


    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody UserEntity user){
        try{
            UserEntity res = userService.save(user);
            return response.success(codes.created(), messages.created(), res, null);
        }catch (Exception e){
            return response.error(codes.error(), messages.error() + e.getMessage(), null);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserEntity user) {
        try {
            userService.saveUser(user);
        return response.success(codes.created(), messages.created(), true, null);
        } catch (Exception  e) {
            throw new RuntimeException(e.getMessage());
        }
    }

}
