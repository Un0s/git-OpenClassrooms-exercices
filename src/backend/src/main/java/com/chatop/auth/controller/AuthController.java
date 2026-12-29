package com.chatop.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chatop.auth.dto.AuthResponse;
import com.chatop.auth.dto.LoginRequest;
import com.chatop.auth.dto.MeResponse;
import com.chatop.auth.dto.RegisterRequest;
import com.chatop.auth.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentification", description = "Inscription, connexion et profil courant")
public class AuthController {

    private final AuthService authService;

    @Operation(
            summary = "Créer un compte",
            description = "Crée un utilisateur et retourne un token JWT."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Compte créé, token JWT retourné"),
        @ApiResponse(responseCode = "400", description = "Données invalides ou adresse e-mail déjà utilisée")
    })
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.ok(authService.register(request));
    }

    @Operation(
            summary = "Se connecter",
            description = "Authentifie l'utilisateur et retourne un token JWT."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Connexion réussie, token JWT retourné"),
        @ApiResponse(responseCode = "400", description = "Données de connexion invalides"),
        @ApiResponse(responseCode = "401", description = "Adresse e-mail ou mot de passe incorrect")
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        return ResponseEntity.ok(authService.login(request));
    }

    @Operation(
            summary = "Consulter son profil",
            description = "Retourne le profil de l'utilisateur associé au token JWT."
    )
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Profil de l'utilisateur retourné"),
        @ApiResponse(responseCode = "401", description = "Token absent ou invalide")
    })
    @GetMapping("/me")
    public ResponseEntity<MeResponse> me(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.ok(
                authService.getCurrentUser(userDetails.getUsername())
        );
    }
}
