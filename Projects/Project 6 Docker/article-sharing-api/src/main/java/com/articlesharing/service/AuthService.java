package com.articlesharing.service;

import com.articlesharing.dto.request.ChangePasswordRequest;
import com.articlesharing.dto.request.LoginRequest;
import com.articlesharing.dto.request.SignupRequest;
import com.articlesharing.dto.request.UpdateContactRequest;
import com.articlesharing.dto.response.ArticleSummaryResponse;
import com.articlesharing.dto.response.AuthResponse;
import com.articlesharing.dto.response.UserProfileResponse;
import com.articlesharing.dto.response.UserSummaryResponse;
import com.articlesharing.exception.ConflictException;
import com.articlesharing.exception.InvalidCredentialsException;
import com.articlesharing.exception.NotFoundException;
import com.articlesharing.model.Article;
import com.articlesharing.model.User;
import com.articlesharing.repository.UserRepository;
import com.articlesharing.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse signup(SignupRequest request) {
        if (userRepository.existsByUsername(request.getUsername()))
            throw new ConflictException("Username is already taken");

        String email = blankToNull(request.getEmail());
        String phoneNumber = blankToNull(request.getPhoneNumber());

        if (email != null && userRepository.existsByEmail(email))
            throw new ConflictException("Email is already registered");
        if (phoneNumber != null && userRepository.existsByPhoneNumber(phoneNumber))
            throw new ConflictException("Phone number is already registered");

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);

        User saved = userRepository.save(user);
        return buildAuthResponse(saved);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash()))
            throw new InvalidCredentialsException("Invalid username or password");

        return buildAuthResponse(user);
    }

    @Transactional(readOnly = true)
    public UserProfileResponse getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        return toProfileResponse(user);
    }

    @Transactional
    public UserProfileResponse updateContact(Long userId, UpdateContactRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        String email = blankToNull(request.getEmail());
        String phoneNumber = blankToNull(request.getPhoneNumber());

        if (email != null && userRepository.existsByEmailAndIdNot(email, userId))
            throw new ConflictException("Email is already registered");
        if (phoneNumber != null && userRepository.existsByPhoneNumberAndIdNot(phoneNumber, userId))
            throw new ConflictException("Phone number is already registered");

        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);

        return toProfileResponse(userRepository.save(user));
    }

    @Transactional
    public void changePassword(Long userId, ChangePasswordRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPasswordHash()))
            throw new InvalidCredentialsException("Current password is incorrect");

        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    private AuthResponse buildAuthResponse(User user) {
        String token = jwtService.generateToken(user.getId(), user.getUsername());
        return new AuthResponse(token, "Bearer", new UserSummaryResponse(user.getId(), user.getUsername()));
    }

    private UserProfileResponse toProfileResponse(User user) {
        List<ArticleSummaryResponse> articles = user.getArticles().stream()
                .map(this::toArticleSummary)
                .toList();

        return new UserProfileResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getCreatedAt(),
                articles
        );
    }

    private ArticleSummaryResponse toArticleSummary(Article article) {
        return new ArticleSummaryResponse(
                article.getId(),
                article.getTitle(),
                article.getAbstractText(),
                article.getPublishedAt(),
                article.getCitationCount(),
                article.getAuthor().getUsername()
        );
    }

    private String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value;
    }
}
