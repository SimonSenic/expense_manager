package com.example.expense_manager.dto.in;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserIn {

    @NotNull
    @Size(min = 3, max = 30)
    private String username;

    @NotNull
    @Email
    private String email;

}
