package com.hamdeen.expensetrackerapi.repositories;

import com.hamdeen.expensetrackerapi.entities.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}
