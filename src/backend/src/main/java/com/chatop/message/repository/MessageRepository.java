package com.chatop.message.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chatop.message.entity.Message;

public interface MessageRepository extends JpaRepository<Message, Integer> {
}
