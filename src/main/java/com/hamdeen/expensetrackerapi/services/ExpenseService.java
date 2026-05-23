package com.hamdeen.expensetrackerapi.services;

import com.hamdeen.expensetrackerapi.dtos.AddExpenseRequest;
import com.hamdeen.expensetrackerapi.dtos.ExpenseDto;
import com.hamdeen.expensetrackerapi.entities.Category;
import com.hamdeen.expensetrackerapi.entities.Expense;
import com.hamdeen.expensetrackerapi.exceptions.CategoryNotFoundException;
import com.hamdeen.expensetrackerapi.exceptions.ExpenseNotFoundException;
import com.hamdeen.expensetrackerapi.mappers.ExpenseMapper;
import com.hamdeen.expensetrackerapi.repositories.CategoryRepository;
import com.hamdeen.expensetrackerapi.repositories.ExpenseRepository;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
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

    public List<ExpenseDto> getAllExpenses(String filter) {
        var today = LocalDateTime.now();
        List<Expense> expenses = new ArrayList<>();
        var userId = userService.getCurrentUser().getId();
        switch (filter) {
            case "week" -> expenses = expenseRepository.findAllByUserIdAndCreatedAtBetween(userId, today.minusWeeks(1), today);
            case "month" -> expenses = expenseRepository.findAllByUserIdAndCreatedAtBetween(userId, today.minusMonths(1), today);
            case "3months" -> expenses = expenseRepository.findAllByUserIdAndCreatedAtBetween(userId, today.minusMonths(3), today);
            default -> expenses = expenseRepository.findAllByUserId(userId);
        }

        return expenses.stream()
                .map(expenseMapper::toExpenseDto)
                .toList();
    }

    public ExpenseDto getExpenseById(Long id) {
        var expense = getExpense(id);
        return expenseMapper.toExpenseDto(expense);
    }

    public ExpenseDto updateExpense(Long id, AddExpenseRequest request) {
        var expense = getExpense(id);

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(getCategoryById(request.getCategoryId()));
        expense.setUpdatedAt(LocalDateTime.now());

        expenseRepository.save(expense);

        return expenseMapper.toExpenseDto(expense);
    }

    public void  deleteExpense(Long id) {
        var expense = getExpense(id);
        expenseRepository.delete(expense);
    }

    private @NonNull Expense getExpense(Long id) {
        var expense = expenseRepository.findByIdAndUserId(id, userService.getCurrentUser().getId()).orElse(null);
        if (expense == null) throw new ExpenseNotFoundException();
        return expense;
    }

    public Category getCategoryById(int categoryId) {
        var  category = categoryRepository.findById(categoryId).orElse(null);
        if (category == null) throw new CategoryNotFoundException();
        return category;
    }
}
