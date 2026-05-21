package com.example.expense_manager.mapper;

import com.example.expense_manager.dto.UserDTO;
import com.example.expense_manager.dto.in.UserIn;
import com.example.expense_manager.entity.User;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDTO entityToDTO(User user);

    User dtoToEntity(UserIn userIn);

    default Page<UserDTO> entityToDTOs(Page<User> users){
        return users.map(this::entityToDTO);
    }

}
