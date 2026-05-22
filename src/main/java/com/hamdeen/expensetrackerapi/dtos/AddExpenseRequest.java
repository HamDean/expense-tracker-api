package com.hamdeen.expensetrackerapi.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddExpenseRequest {
    @NotNull
    private String title;

    @NotNull(message = "amount is required")
    private double amount;

    @NotNull
    private Integer categoryId;
}
