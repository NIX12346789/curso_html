package com.agency.Enterprice.Configuration;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agency.Enterprice.Middlewares.Codes;
import com.agency.Enterprice.Middlewares.Messages;
import com.agency.Enterprice.Middlewares.ResponseUtils;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("api/v1/configuration")
@RequiredArgsConstructor


public class ConfigurationController {

    private final ConfigurationService configurationService;

    Codes codes = new Codes();
    Messages messages = new Messages();
    ResponseUtils response = new ResponseUtils();


    @PostMapping("/save")
    public ResponseEntity<?> save(@Valid @RequestBody ConfigurationEntity configuration){
        try{
            ConfigurationEntity res = configurationService.save(configuration);
            return response.success(codes.created(), messages.created(), res, null);
        }catch (Exception e){
            return response.error(codes.error(), messages.error() + e.getMessage(), null);
        }
    }
}
