package com.hamdeen.expensetrackerapi.services;

import com.hamdeen.expensetrackerapi.dtos.ExpenseDto;
import com.hamdeen.expensetrackerapi.entities.Category;
import com.hamdeen.expensetrackerapi.entities.Expense;
import com.hamdeen.expensetrackerapi.exceptions.CategoryNotFoundException;
import com.hamdeen.expensetrackerapi.mappers.ExpenseMapper;
import com.hamdeen.expensetrackerapi.repositories.CategoryRepository;
import com.hamdeen.expensetrackerapi.repositories.ExpenseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final UserService userService;
    private final ExpenseMapper expenseMapper;

    public ExpenseDto createExpense(String title, double amount, int categoryId) {
        var expense = new Expense();
        expense.setTitle(title);
        expense.setAmount(amount);
        expense.setCreatedAt(LocalDateTime.now());
        expense.setUpdatedAt(LocalDateTime.now());
        expense.setCategory(getCategoryById(categoryId));
        expense.setUser(userService.getCurrentUser());
        expenseRepository.save(expense);
        return expenseMapper.toExpenseDto(expense);
    }

    public List<ExpenseDto> getAllExpenses() {
        var expenses = expenseRepository.findAllByUserId(userService.getCurrentUser().getId());
        return expenses.stream()
                .map(expenseMapper::toExpenseDto)
                .toList();
    }

    public Category getCategoryById(int categoryId) {
        var  category = categoryRepository.findById(categoryId).orElse(null);
        if (category == null) throw new CategoryNotFoundException();
        return category;
    }
}
