package com.chatop.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chatop.rental.entity.Rental;

public interface RentalRepository extends JpaRepository<Rental, Integer> {
}
