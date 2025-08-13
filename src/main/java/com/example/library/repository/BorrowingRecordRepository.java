package com.example.library.repository;

import com.example.library.model.Book;
import com.example.library.model.BorrowingRecord;
import com.example.library.model.User;
import org.springframework.data.domain.Page; // NEW: Import Spring's Page
import org.springframework.data.domain.Pageable; // NEW: Import Spring's Pageable
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for BorrowingRecord entities.
 * Extends JpaRepository to inherit standard CRUD operations.
 * Spring Data JPA automatically provides implementations for these methods
 * and custom derived query methods defined here.
 * Now supports pagination.
 */
@Repository
public interface BorrowingRecordRepository extends JpaRepository<BorrowingRecord, Long> {

    /**
     * Finds borrowing records by user and a specific status with pagination.
     * @param user The User entity.
     * @param status The status of the borrowing record (e.g., "BORROWED", "RETURNED", "OVERDUE").
     * @param pageable Pagination and sorting information.
     * @return A Page of borrowing records matching the criteria.
     */
    Page<BorrowingRecord> findByUserAndStatus(User user, String status, Pageable pageable);

    /**
     * Finds borrowing records by book and a specific status with pagination.
     * @param book The Book entity.
     * @param status The status of the borrowing record.
     * @param pageable Pagination and sorting information.
     * @return A Page of borrowing records matching the criteria.
     */
    Page<BorrowingRecord> findByBookAndStatus(Book book, String status, Pageable pageable);

    /**
     * Finds an active borrowing record for a specific user and book combination
     * (where `status` matches).
     * @param user The User entity.
     * @param book The Book entity.
     * @param status The status to check for (e.g., "BORROWED").
     * @return An Optional containing the BorrowingRecord if found, otherwise empty.
     */
    Optional<BorrowingRecord> findByUserAndBookAndStatus(User user, Book book, String status);

    // Keeping original List return types for flexibility if needed elsewhere
    List<BorrowingRecord> findByUserAndStatus(User user, String status);
    List<BorrowingRecord> findByBookAndStatus(Book book, String status);

    List<BorrowingRecord> findByUserAndIsActiveLoanTrue(User user);

    Optional<Object> findByBookAndIsActiveLoanTrue(Book bookToDelete);
}
