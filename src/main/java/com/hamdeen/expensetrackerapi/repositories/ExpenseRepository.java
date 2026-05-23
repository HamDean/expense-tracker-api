package com.hamdeen.expensetrackerapi.repositories;

import com.hamdeen.expensetrackerapi.entities.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findAllByUserId(Long userId);

    List<Expense> findAllByUserIdAndCreatedAtBetween(Long userId, LocalDateTime deteBegin, LocalDateTime deteEnd);

    Optional<Expense> findByIdAndUserId(Long id, Long userId);
}
