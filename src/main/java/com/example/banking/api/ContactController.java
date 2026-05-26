package com.example.banking.api;

import com.example.banking.dto.EmailRequest;
import com.example.banking.dto.PhoneRequest;
import com.example.banking.service.ContactService;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/me")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping("/emails")
    @ResponseStatus(HttpStatus.CREATED)
    public void addEmail(Authentication authentication, @Valid @RequestBody EmailRequest request) {
        contactService.addEmail(CurrentUser.id(authentication), request);
    }

    @PutMapping("/emails/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateEmail(Authentication authentication, @PathVariable Long id,
                            @Valid @RequestBody EmailRequest request) {
        contactService.updateEmail(CurrentUser.id(authentication), id, request);
    }

    @DeleteMapping("/emails/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmail(Authentication authentication, @PathVariable Long id) {
        contactService.deleteEmail(CurrentUser.id(authentication), id);
    }

    @PostMapping("/phones")
    @ResponseStatus(HttpStatus.CREATED)
    public void addPhone(Authentication authentication, @Valid @RequestBody PhoneRequest request) {
        contactService.addPhone(CurrentUser.id(authentication), request);
    }

    @PutMapping("/phones/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updatePhone(Authentication authentication, @PathVariable Long id,
                            @Valid @RequestBody PhoneRequest request) {
        contactService.updatePhone(CurrentUser.id(authentication), id, request);
    }

    @DeleteMapping("/phones/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePhone(Authentication authentication, @PathVariable Long id) {
        contactService.deletePhone(CurrentUser.id(authentication), id);
    }
}
