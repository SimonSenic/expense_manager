package com.example.expense_manager.controller;

import com.example.expense_manager.dto.UserDTO;
import com.example.expense_manager.dto.in.UserIn;
import com.example.expense_manager.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping(value = "/create-user", produces = MediaType.APPLICATION_JSON_VALUE)
    public UserDTO createUser(@RequestBody @Valid UserIn userIn){
        return userService.createUser(userIn);
    }

    @GetMapping(value = "/get-users", produces = MediaType.APPLICATION_JSON_VALUE)
    public Page<UserDTO> getUsers(Pageable pageable){
        return userService.getUsers(pageable);
    }

}
