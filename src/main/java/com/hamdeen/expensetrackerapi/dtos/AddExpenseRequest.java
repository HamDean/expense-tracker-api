package com.hamdeen.expensetrackerapi.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddExpenseRequest {
    @NotNull
    private String title;

    @NotNull
    private Integer categoryId;

    @NotNull
    private Double amount;
}
