package com.agency.LinkDomain.LinkUser;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agency.LinkDomain.Middlewares.Codes;
import com.agency.LinkDomain.Middlewares.Messages;
import com.agency.LinkDomain.Middlewares.ResponseUtils;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:8082")
@RestController
@RequestMapping("api/v1/link/user")
@RequiredArgsConstructor
public class LinkUserController {
    
    private final LinkUserService linkUserService;

    private final Codes codes = new Codes();
    private final Messages messages = new Messages();

    
    @PostMapping("/create/{idUser}/{idLink}")
    public ResponseEntity<?> createLinkToUser(
            @PathVariable("idUser") long idUser,
            @PathVariable("idLink") long idLink) {

        try {
            boolean result = linkUserService.createLinkToUser(idUser, idLink);
            if (result) {
                return ResponseEntity.ok("Link asignado correctamente al usuario con ID " + idUser);
            } else {
                return ResponseEntity.badRequest().body("No se pudo asignar el link al usuario.");
            }
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body("Error al asignar link: " + e.getMessage());
        }
    }
    @DeleteMapping("/delete/{idUser}/{idLink}")
    public ResponseEntity<Void> deleteLinkToUser(
            @PathVariable long idUser,
            @PathVariable long idLink) {

        linkUserService.deleteLinkToUser(idUser, idLink);
        return ResponseEntity.noContent().build();
    }
}
