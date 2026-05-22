package com.hamdeen.expensetrackerapi.mappers;

import com.hamdeen.expensetrackerapi.dtos.ExpenseDto;
import com.hamdeen.expensetrackerapi.entities.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {
    @Mapping(target = "createdAt", dateFormat = "dd-MM-yyyy HH:mm")
    @Mapping(target = "category", expression = "java(expense.getCategory().getName())")
    ExpenseDto toExpenseDto(Expense expense);
}
