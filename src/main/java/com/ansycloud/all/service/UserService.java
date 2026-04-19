package com.ansycloud.all.service;

import com.ansycloud.all.dto.user.CreateUserRequest;
import com.ansycloud.all.dto.user.CreateUserResponse;
import com.ansycloud.all.dto.user.LoginRequest;
import com.ansycloud.all.dto.user.LoginResponse;
import com.ansycloud.all.model.User;
import com.ansycloud.all.repository.EmailVerificationRepository;
import com.ansycloud.all.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final EmailVerificationRepository emailVerificationRepository;

    public UserService(UserRepository userRepository,
                       EmailVerificationRepository emailVerificationRepository) {
        this.userRepository = userRepository;
        this.emailVerificationRepository = emailVerificationRepository;
    }

    @Transactional
    public CreateUserResponse createUser(CreateUserRequest request) {
        // 이메일 중복 확인
        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "이미 사용 중인 이메일입니다.");
        }

        // 이메일 인증 여부 확인
        emailVerificationRepository.findByEmail(request.email())
                .filter(v -> v.isVerified())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "이메일 인증이 완료되지 않았습니다."));

        // 유저 저장 (평문 비밀번호)
        User user = new User(request.email(), request.password(), "user");
        userRepository.save(user);

        // 인증 정보 삭제
        emailVerificationRepository.deleteByEmail(request.email());

        return new CreateUserResponse(user.getEmail());
    }

    @Transactional
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "이메일 또는 비밀번호가 올바르지 않습니다."));

        if (!user.getPwd().equals(request.password())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "이메일 또는 비밀번호가 올바르지 않습니다.");
        }

        return new LoginResponse(user.getEmail());
    }
}
