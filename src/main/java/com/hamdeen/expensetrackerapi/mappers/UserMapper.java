package com.hamdeen.expensetrackerapi.mappers;

import com.hamdeen.expensetrackerapi.dtos.UserDto;
import com.hamdeen.expensetrackerapi.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toUserDto(User user);
}
