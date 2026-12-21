package com.chatop.message.service;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chatop.common.dto.ApiMessageResponse;
import com.chatop.exception.ResourceNotFoundException;
import com.chatop.message.dto.MessageRequest;
import com.chatop.message.entity.Message;
import com.chatop.message.repository.MessageRepository;
import com.chatop.rental.repository.RentalRepository;
import com.chatop.user.repository.UserRepository;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final RentalRepository rentalRepository;
    private final UserRepository userRepository;

    public MessageService(
            MessageRepository messageRepository,
            RentalRepository rentalRepository,
            UserRepository userRepository
    ) {
        this.messageRepository = messageRepository;
        this.rentalRepository = rentalRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ApiMessageResponse sendMessage(
            MessageRequest request,
            String authenticatedEmail
    ) {
        var user = userRepository.findByEmail(authenticatedEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!user.getId().equals(request.userId())) {
            throw new AccessDeniedException(
                    "The user_id must match the authenticated user"
            );
        }

        var rental = rentalRepository.findById(request.rentalId())
                .orElseThrow(() -> new ResourceNotFoundException("Rental not found"));

        Message message = new Message(
                request.message().trim(),
                rental,
                user
        );

        messageRepository.save(message);
        return new ApiMessageResponse("Message send with success");
    }
}
