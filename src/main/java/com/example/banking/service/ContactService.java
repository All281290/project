package com.example.banking.service;

import com.example.banking.dto.EmailRequest;
import com.example.banking.dto.PhoneRequest;
import com.example.banking.entity.EmailData;
import com.example.banking.entity.PhoneData;
import com.example.banking.entity.User;
import com.example.banking.exception.ApiException;
import com.example.banking.repository.EmailDataRepository;
import com.example.banking.repository.PhoneDataRepository;
import com.example.banking.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContactService {

    private static final Logger log = LoggerFactory.getLogger(ContactService.class);

    private final UserRepository userRepository;
    private final EmailDataRepository emailRepository;
    private final PhoneDataRepository phoneRepository;

    public ContactService(UserRepository userRepository, EmailDataRepository emailRepository,
                          PhoneDataRepository phoneRepository) {
        this.userRepository = userRepository;
        this.emailRepository = emailRepository;
        this.phoneRepository = phoneRepository;
    }

    @Transactional
    public void addEmail(Long userId, EmailRequest request) {
        ensureEmailIsFree(request.getEmail());
        User user = loadUser(userId);
        EmailData email = new EmailData();
        email.setUser(user);
        email.setEmail(request.getEmail().toLowerCase());
        saveEmail(email, "add");
        log.info("User {} added email {}", userId, request.getEmail());
    }

    @Transactional
    public void updateEmail(Long userId, Long emailId, EmailRequest request) {
        EmailData email = emailRepository.findByIdAndUserId(emailId, userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Email not found"));
        if (!email.getEmail().equalsIgnoreCase(request.getEmail())) {
            ensureEmailIsFree(request.getEmail());
            email.setEmail(request.getEmail().toLowerCase());
            saveEmail(email, "update");
        }
        log.info("User {} updated email {}", userId, emailId);
    }

    @Transactional
    public void deleteEmail(Long userId, Long emailId) {
        EmailData email = emailRepository.findByIdAndUserId(emailId, userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Email not found"));
        if (emailRepository.countByUserId(userId) <= 1) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "User must have at least one email");
        }
        emailRepository.delete(email);
        log.info("User {} deleted email {}", userId, emailId);
    }

    @Transactional
    public void addPhone(Long userId, PhoneRequest request) {
        ensurePhoneIsFree(request.getPhone());
        User user = loadUser(userId);
        PhoneData phone = new PhoneData();
        phone.setUser(user);
        phone.setPhone(request.getPhone());
        savePhone(phone, "add");
        log.info("User {} added phone {}", userId, request.getPhone());
    }

    @Transactional
    public void updatePhone(Long userId, Long phoneId, PhoneRequest request) {
        PhoneData phone = phoneRepository.findByIdAndUserId(phoneId, userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Phone not found"));
        if (!phone.getPhone().equals(request.getPhone())) {
            ensurePhoneIsFree(request.getPhone());
            phone.setPhone(request.getPhone());
            savePhone(phone, "update");
        }
        log.info("User {} updated phone {}", userId, phoneId);
    }

    @Transactional
    public void deletePhone(Long userId, Long phoneId) {
        PhoneData phone = phoneRepository.findByIdAndUserId(phoneId, userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Phone not found"));
        if (phoneRepository.countByUserId(userId) <= 1) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "User must have at least one phone");
        }
        phoneRepository.delete(phone);
        log.info("User {} deleted phone {}", userId, phoneId);
    }

    private User loadUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
    }

    private void ensureEmailIsFree(String email) {
        if (emailRepository.existsByEmailIgnoreCase(email)) {
            throw new ApiException(HttpStatus.CONFLICT, "Email already used");
        }
    }

    private void ensurePhoneIsFree(String phone) {
        if (phoneRepository.existsByPhone(phone)) {
            throw new ApiException(HttpStatus.CONFLICT, "Phone already used");
        }
    }

    private void saveEmail(EmailData email, String operation) {
        try {
            emailRepository.save(email);
        } catch (DataIntegrityViolationException ex) {
            throw new ApiException(HttpStatus.CONFLICT, "Email already used during " + operation);
        }
    }

    private void savePhone(PhoneData phone, String operation) {
        try {
            phoneRepository.save(phone);
        } catch (DataIntegrityViolationException ex) {
            throw new ApiException(HttpStatus.CONFLICT, "Phone already used during " + operation);
        }
    }
}
