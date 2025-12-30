package com.agency.Enterprice.Enterprice;

import java.util.Map;

/**
 * @author Yonatan Pacco Ylla
 */
import org.aspectj.lang.reflect.CodeSignature;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agency.Enterprice.Middlewares.Codes;
import com.agency.Enterprice.Middlewares.Messages;
import com.agency.Enterprice.Middlewares.ResponseUtils;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("api/v1/enterprice")
@RequiredArgsConstructor

public class EnterpriceController {
    
    private final EnterpriceService enterpriceService;
    private final EnterpriceRepository enterpriceRepository;

    Codes codes = new Codes();
    Messages messages = new Messages();
    ResponseUtils response = new ResponseUtils();


    @PostMapping("/save")
    public ResponseEntity<?> save(@Valid @RequestBody Enterprice enterprice){
        try{
            if (enterprice.getIdEnterpriceReference() != null) { 
                enterpriceRepository.findById(enterprice.getIdEnterpriceReference())
                .orElseThrow(() -> new RuntimeException("Empresa referenciada no existe"));
            }

            Enterprice res = enterpriceService.save(enterprice);
            return response.success(codes.created(), messages.created(), res, null);
        }catch (Exception e){
            return response.error(codes.error(), messages.error() + e.getMessage(), null);
        }
    }

    @PutMapping("/update/{id_enterprice}")
    public ResponseEntity<?> update(@PathVariable("id_enterprice") Long id, @RequestBody Enterprice enterpriceUpdate) {
        try {

            Enterprice updated = enterpriceService.update(id, enterpriceUpdate);
            return response.success(codes.ok(), messages.updated(), updated, null);

        } catch (Exception e) {
            return response.error(codes.error(), messages.error() + e.getMessage(), null);
        }
    }
}