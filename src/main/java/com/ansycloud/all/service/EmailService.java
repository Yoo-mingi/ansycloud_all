package com.ansycloud.all.service;

import com.ansycloud.all.model.EmailVerification;
import com.ansycloud.all.repository.EmailVerificationRepository;
import com.ansycloud.all.repository.UserRepository;
import jakarta.persistence.EntityManager;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;

@Service
public class EmailService {

    private final JavaMailSender javaMailSender;
    private final EmailVerificationRepository emailVerificationRepository;
    private final EntityManager entityManager;
    private final UserRepository userRepository;

    public EmailService(JavaMailSender javaMailSender,
                        EmailVerificationRepository emailVerificationRepository,
                        EntityManager entityManager,
                        UserRepository userRepository) {
        this.javaMailSender = javaMailSender;
        this.emailVerificationRepository = emailVerificationRepository;
        this.entityManager = entityManager;
        this.userRepository = userRepository;
    }

    @Transactional
    public void sendVerificationCode(String email) {
        // 이미 가입된 이메일인지 확인
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalStateException("이미 등록된 사용자입니다.");
        }
        // 6자리 랜덤 코드 생성
        String code = generateCode();

        // 기존 인증 요청 있으면 삭제 후 flush (중복 키 방지)
        emailVerificationRepository.findByEmail(email)
                .ifPresent(v -> {
                    emailVerificationRepository.deleteByEmail(email);
                    entityManager.flush(); // DELETE 먼저 실행되도록 강제
                });

        // DB 저장
        emailVerificationRepository.save(new EmailVerification(email, code));

        // 이메일 발송
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("[AnsyCloud] 이메일 인증번호");
        message.setText("인증번호: " + code + "\n\n5분 안에 입력해 주세요.");
        javaMailSender.send(message);
    }

    @Transactional
    public boolean verifyCode(String email, String code) {
        EmailVerification verification = emailVerificationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("인증 요청을 찾을 수 없습니다."));

        if (verification.isExpired()) {
            throw new RuntimeException("인증번호가 만료되었습니다.");
        }

        if (!verification.isCodeMatch(code)) {
            return false;
        }

        verification.verify();
        return true;
    }

    private String generateCode() {
        SecureRandom random = new SecureRandom();
        int code = random.nextInt(900000) + 100000; // 100000 ~ 999999
        return String.valueOf(code);
    }
}