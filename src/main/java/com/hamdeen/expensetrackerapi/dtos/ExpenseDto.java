package com.hamdeen.expensetrackerapi.dtos;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExpenseDto {
    private long id;
    private String title;
    private double amount;
    private LocalDateTime createdAt; // TODO - change to readable format
}
