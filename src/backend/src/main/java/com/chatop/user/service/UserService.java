package com.chatop.user.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chatop.auth.dto.MeResponse;
import com.chatop.exception.ResourceNotFoundException;
import com.chatop.user.repository.UserRepository;

@Service
public class UserService {

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public MeResponse getUserById(Integer id) {
        return userRepository.findById(id)
                .map(MeResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
