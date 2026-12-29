package com.chatop.rental.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chatop.common.dto.ApiMessageResponse;
import com.chatop.rental.dto.RentalCreateRequest;
import com.chatop.rental.dto.RentalItemResponse;
import com.chatop.rental.dto.RentalUpdateRequest;
import com.chatop.rental.dto.RentalsResponse;
import com.chatop.rental.service.RentalService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/rentals")
@Tag(name = "Locations", description = "Consultation et gestion des locations")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @Operation(
            summary = "Lister les locations",
            description = "Retourne la liste des locations."
    )
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste des locations retournée"),
        @ApiResponse(responseCode = "401", description = "Token absent ou invalide")
    })
    @GetMapping
    public ResponseEntity<RentalsResponse> getAllRentals() {
        return ResponseEntity.ok(rentalService.getAllRentals());
    }

    @Operation(
            summary = "Consulter une location",
            description = "Retourne les détails d'une location identifiée par son ID."
    )
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Location retournée"),
        @ApiResponse(responseCode = "401", description = "Token absent ou invalide"),
        @ApiResponse(responseCode = "404", description = "Location introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<RentalItemResponse> getRentalById(
            @Parameter(description = "Identifiant de la location", example = "1")
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(rentalService.getRentalById(id));
    }

    @Operation(
            summary = "Créer une location",
            description = "Crée une location avec une image. Envoyer les champs "
            + "name, surface, price, picture et description en multipart/form-data."
    )
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Location créée"),
        @ApiResponse(responseCode = "400", description = "Données invalides ou image refusée"),
        @ApiResponse(responseCode = "401", description = "Token absent ou invalide"),
        @ApiResponse(responseCode = "500", description = "Erreur lors du stockage de l'image")
    })
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiMessageResponse> createRental(
            @Valid @ModelAttribute RentalCreateRequest request,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.ok(
                rentalService.createRental(request, userDetails.getUsername())
        );
    }

    @Operation(
            summary = "Modifier une location",
            description = "Modifie les champs name, surface, price et description "
            + "en multipart/form-data. L'utilisateur authentifié doit être propriétaire."
    )
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Location modifiée"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "401", description = "Token absent ou invalide"),
        @ApiResponse(responseCode = "403", description = "L'utilisateur n'est pas propriétaire"),
        @ApiResponse(responseCode = "404", description = "Location introuvable")
    })
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiMessageResponse> updateRental(
            @Parameter(description = "Identifiant de la location", example = "1")
            @PathVariable Integer id,
            @Valid @ModelAttribute RentalUpdateRequest request,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.ok(
                rentalService.updateRental(id, request, userDetails.getUsername())
        );
    }
}
