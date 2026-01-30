package com.agency.LinkDomain.Link;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.agency.LinkDomain.Link.Dto.LinkDto;
import com.agency.LinkDomain.Middlewares.Codes;
import com.agency.LinkDomain.Middlewares.Messages;
import com.agency.LinkDomain.Middlewares.ResponseUtils;
import lombok.RequiredArgsConstructor;
import java.util.List;

@CrossOrigin(origins = "http://localhost:8082")
@RestController
@RequestMapping("api/v1/link")
@RequiredArgsConstructor
public class LinkController {

    private final LinkService linkService;
    private final Codes codes = new Codes();
    private final Messages messages = new Messages();

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody LinkDto link) {
        try {
            Boolean res = linkService.save(link);
            return ResponseUtils.success(codes.created(), messages.created(), res);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + e.getMessage());
        }
    }

    @GetMapping("/get/link/by/id/{id}")
    public ResponseEntity<?> getLinkById(@PathVariable Long id) {
        try {
            LinkDto link = linkService.getLinkById(id);
            return ResponseUtils.success(codes.ok(), messages.ok(), link);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + ": " + e.getMessage());
        }
    }

    @PutMapping("/update/link")
    public ResponseEntity<?> updateLink(@RequestBody LinkDto linkDto) {

        try {
            Boolean res = linkService.updateLink(linkDto);
            return ResponseUtils.success(codes.ok(), messages.updated(), res);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + ": " + e.getMessage());
        }
    }
    @PutMapping("/update/link/and/category")
    public ResponseEntity<?> updateLinkAndCategory(@RequestBody LinkDto linkDto) {

        try {
            Boolean res = linkService.updateLinkAndCategory(linkDto);
            return ResponseUtils.success(codes.ok(), messages.updated(), res);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + ": " + e.getMessage());
        }
    }

    @GetMapping("/get/all/link/to/one/user/{idUsuario}/{idCategory}")
    public ResponseEntity<?> getAllLinkToOneUser(@PathVariable("idUsuario") Long idUsuario, @PathVariable("idCategory") Long idCategory) {
        try {
            List<LinkDto> link = linkService.getAllLinkToOneUser(idUsuario, idCategory);
            return ResponseUtils.success(codes.ok(), messages.updated(), link);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + e.getMessage());
        }
    }
    @GetMapping("/get/all/link/to/admin/{idUsuario}/{idCategory}")
    public ResponseEntity<?> getAllLinkToAdmin(@PathVariable("idUsuario") Long idUsuario, @PathVariable("idCategory") Long idCategory) {
        try {
            List<LinkDto> link = linkService.getAllLinkToAdmin(idUsuario, idCategory);
            return ResponseUtils.success(codes.ok(), messages.updated(), link);
        } catch (Exception e) {
            return ResponseUtils.error(codes.error(), messages.error() + e.getMessage());
        }
    }

}
