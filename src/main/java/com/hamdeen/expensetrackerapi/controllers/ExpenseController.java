package com.hamdeen.expensetrackerapi.controllers;

import com.hamdeen.expensetrackerapi.dtos.AddExpenseRequest;
import com.hamdeen.expensetrackerapi.dtos.ExpenseDto;
import com.hamdeen.expensetrackerapi.services.ExpenseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/expenses")
@AllArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseDto> addExpense(
            @Valid @RequestBody AddExpenseRequest request,
            UriComponentsBuilder uriComponentsBuilder
    ) {
        var expenseDto = expenseService.createExpense(request.getTitle(), request.getAmount(), request.getCategoryId());
        var uri =  uriComponentsBuilder.path("/expenses/{id}").buildAndExpand(expenseDto.getId()).toUri();

        return ResponseEntity.created(uri).body(expenseDto);
    }
}
