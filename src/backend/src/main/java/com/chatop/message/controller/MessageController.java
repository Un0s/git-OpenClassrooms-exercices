package com.chatop.message.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chatop.common.dto.ApiMessageResponse;
import com.chatop.message.dto.MessageRequest;
import com.chatop.message.service.MessageService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
@Tag(name = "Messages", description = "Envoi de messages à propos des locations")
public class MessageController {

    private final MessageService messageService;

    @Operation(
            summary = "Envoyer un message",
            description = "Envoie un message à propos d'une location. "
                    + "Le user_id doit correspondre à l'utilisateur du token JWT."
    )
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Message envoyé"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "401", description = "Token absent ou invalide"),
        @ApiResponse(responseCode = "403", description = "user_id différent de l'utilisateur authentifié"),
        @ApiResponse(responseCode = "404", description = "Utilisateur ou location introuvable")
    })
    @PostMapping
    public ResponseEntity<ApiMessageResponse> sendMessage(
            @Valid @RequestBody MessageRequest request,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.ok(
                messageService.sendMessage(request, userDetails.getUsername())
        );
    }
}