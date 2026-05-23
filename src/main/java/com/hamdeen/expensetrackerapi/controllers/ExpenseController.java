package com.hamdeen.expensetrackerapi.controllers;

import com.hamdeen.expensetrackerapi.dtos.AddExpenseRequest;
import com.hamdeen.expensetrackerapi.dtos.ExpenseDto;
import com.hamdeen.expensetrackerapi.exceptions.CategoryNotFoundException;
import com.hamdeen.expensetrackerapi.exceptions.ExpenseNotFoundException;
import com.hamdeen.expensetrackerapi.services.ExpenseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/expenses")
@AllArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;

    // ENDPOINTS
    @PostMapping
    public ResponseEntity<ExpenseDto> addExpense(
            @Valid @RequestBody AddExpenseRequest request,
            UriComponentsBuilder uriComponentsBuilder
    ) {
        var expenseDto = expenseService.createExpense(request.getTitle(), request.getAmount(), request.getCategoryId());
        var uri =  uriComponentsBuilder.path("/expenses/{id}").buildAndExpand(expenseDto.getId()).toUri();

        return ResponseEntity.created(uri).body(expenseDto);
    }

    @GetMapping
    public List<ExpenseDto> getAllExpenses(
            @RequestParam(required = false, name = "filter", defaultValue = "") String filter
    ) {
        return expenseService.getAllExpenses(filter);
    }

    @GetMapping("/{id}")
    public ExpenseDto getExpense(@PathVariable Long id) {
        return  expenseService.getExpenseById(id);
    }

    @PutMapping("/{id}")
    public ExpenseDto updateExpense(
            @PathVariable Long id,
            @RequestBody AddExpenseRequest request) {
        return expenseService.updateExpense(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }


    // EXCEPTION HANDLERS
    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleCategoryNotFound() {
        var error = Map.of("message", "Category Not Found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(ExpenseNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleExpenseNotFound() {
        var error = Map.of("message", "Expense Not Found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
