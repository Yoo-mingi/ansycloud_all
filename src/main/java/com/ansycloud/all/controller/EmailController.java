package com.ansycloud.all.controller;

import com.ansycloud.all.dto.email.EmailAuthRequest;
import com.ansycloud.all.dto.email.EmailVerifyRequest;
import com.ansycloud.all.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mailauth")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    // 인증번호 발송
    @PostMapping
    public ResponseEntity<String> sendCode(@RequestBody EmailAuthRequest request) {
        try {
            emailService.sendVerificationCode(request.email());
            return ResponseEntity.ok().build();
        } catch (IllegalStateException ise) {
            // 이미 가입된 사용자
            return ResponseEntity.status(409).body(ise.getMessage());
        }
    }

    // 인증번호 검증
    @PostMapping("/verify")
    public ResponseEntity<Void> verifyCode(@RequestBody EmailVerifyRequest request) {
        boolean result = emailService.verifyCode(request.email(), request.code());
        if (!result) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok().build();
    }
}