package com.chatop.rental.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chatop.exception.ResourceNotFoundException;
import com.chatop.rental.dto.RentalCreateRequest;
import com.chatop.rental.dto.RentalItemResponse;
import com.chatop.rental.dto.RentalsResponse;
import com.chatop.rental.entity.Rental;
import com.chatop.rental.repository.RentalRepository;
import com.chatop.common.dto.ApiMessageResponse;
import com.chatop.rental.dto.RentalUpdateRequest;
import com.chatop.user.entity.User;
import com.chatop.user.repository.UserRepository;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final UserRepository userRepository;
    private final ImageStorageService imageStorageService;

    public RentalService(RentalRepository rentalRepository, ImageStorageService imageStorageService, UserRepository userRepository) {
        this.rentalRepository = rentalRepository;
        this.userRepository = userRepository;
        this.imageStorageService = imageStorageService;
    }

    @Transactional(readOnly = true)
    public RentalsResponse getAllRentals() {
        List<RentalItemResponse> rentals = rentalRepository.findAll()
                .stream()
                .map(RentalItemResponse::from)
                .toList();

        return new RentalsResponse(rentals);
    }

    @Transactional(readOnly = true)
    public RentalItemResponse getRentalById(Integer id) {
        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rental not found"));

        return RentalItemResponse.from(rental);
    }

    @Transactional
    public ApiMessageResponse createRental(
            RentalCreateRequest request,
            String authenticatedEmail
    ) {
        User owner = userRepository.findByEmail(authenticatedEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String pictureUrl = imageStorageService.store(request.picture());

        Rental rental = new Rental(
                request.name().trim(),
                request.surface(),
                request.price(),
                pictureUrl,
                request.description().trim(),
                owner
        );

        rentalRepository.save(rental);
        return new ApiMessageResponse("Rental created !");
    }

    @Transactional
    public ApiMessageResponse updateRental(
            Integer id,
            RentalUpdateRequest request,
            String authenticatedEmail
    ) {
        User authenticatedUser = userRepository.findByEmail(authenticatedEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rental not found"));

        if (!rental.getOwner().getId().equals(authenticatedUser.getId())) {
            throw new org.springframework.security.access.AccessDeniedException(
                    "You cannot update this rental"
            );
        }

        rental.updateDetails(
                request.name().trim(),
                request.surface(),
                request.price(),
                request.description().trim()
        );

        return new ApiMessageResponse("Rental updated !");
    }

}
