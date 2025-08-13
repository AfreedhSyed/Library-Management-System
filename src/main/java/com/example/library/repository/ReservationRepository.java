package com.example.library.repository;

import com.example.library.model.Book;
import com.example.library.model.Reservation;
import com.example.library.model.User;
import org.springframework.data.domain.Page; // NEW: Import Spring's Page
import org.springframework.data.domain.Pageable; // NEW: Import Spring's Pageable
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Reservation entities.
 * Extends JpaRepository to inherit standard CRUD operations.
 * Spring Data JPA automatically provides implementations for these methods
 * and custom derived query methods defined here.
 * Now supports pagination.
 */
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /**
     * Finds reservations by user and a specific status with pagination.
     * @param user The User entity.
     * @param status The status of the reservation (e.g., "ACTIVE", "CANCELLED", "FULFILLED").
     * @param pageable Pagination and sorting information.
     * @return A Page of reservations matching the criteria.
     */
    Page<Reservation> findByUserAndStatus(User user, String status, Pageable pageable);

    /**
     * Finds reservations by book and a specific status with pagination.
     * @param book The Book entity.
     * @param status The status of the reservation.
     * @param pageable Pagination and sorting information.
     * @return A Page of reservations matching the criteria.
     */
    Page<Reservation> findByBookAndStatus(Book book, String status, Pageable pageable);

    /**
     * Finds an active reservation for a specific user and book combination
     * (where `status` matches).
     * @param user The User entity.
     * @param book The Book entity.
     * @param status The status to check for (e.g., "ACTIVE").
     * @return An Optional containing the Reservation if found, otherwise empty.
     */
    Optional<Reservation> findByUserAndBookAndStatus(User user, Book book, String status);

    // Keeping the original List return types for flexibility if needed elsewhere
    // Although for REST API responses, Page will be preferred.
    List<Reservation> findByUserAndStatus(User user, String status);
    Optional<List<Reservation>> findByBookAndStatus(Book book, String status);
}
