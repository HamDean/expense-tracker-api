package com.hamdeen.expensetrackerapi.repositories;

import com.hamdeen.expensetrackerapi.entities.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findAllByUserId(Long userId);
}
