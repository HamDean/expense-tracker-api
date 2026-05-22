package com.hamdeen.expensetrackerapi.mappers;

import com.hamdeen.expensetrackerapi.dtos.ExpenseDto;
import com.hamdeen.expensetrackerapi.entities.Expense;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {
    ExpenseDto toExpenseDto(Expense expense);
}
