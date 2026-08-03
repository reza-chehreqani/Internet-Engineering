package com.articlesharing.controller;

import com.articlesharing.dto.request.ChangePasswordRequest;
import com.articlesharing.dto.request.UpdateContactRequest;
import com.articlesharing.dto.response.UserProfileResponse;
import com.articlesharing.security.AuthenticatedUser;
import com.articlesharing.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;

    @GetMapping("/me")
    public UserProfileResponse me(Authentication authentication) {
        return authService.getProfile(currentUserId(authentication));
    }

    @PatchMapping("/me/contact")
    public UserProfileResponse updateContact(Authentication authentication,
                                              @Valid @RequestBody UpdateContactRequest request) {
        return authService.updateContact(currentUserId(authentication), request);
    }

    @PatchMapping("/me/password")
    public ResponseEntity<Void> changePassword(Authentication authentication,
                                                @Valid @RequestBody ChangePasswordRequest request) {
        authService.changePassword(currentUserId(authentication), request);
        return ResponseEntity.noContent().build();
    }

    private Long currentUserId(Authentication authentication) {
        return ((AuthenticatedUser) authentication.getPrincipal()).id();
    }
}
