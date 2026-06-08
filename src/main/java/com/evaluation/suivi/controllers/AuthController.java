package com.evaluation.suivi.controllers;

import com.evaluation.suivi.models.LoginRequest;
import com.evaluation.suivi.models.LoginResponse;
import com.evaluation.suivi.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signIn")
    public ResponseEntity<LoginResponse> signIn(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.signIn(request);
        return ResponseEntity.ok(response);
    }
}
