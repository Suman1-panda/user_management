package com.project.user.management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.project.user.management.dto.*;
import com.project.user.management.service.UsersService;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UsersService service;

    public UsersController(UsersService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody UsersRequestDto dto) {
        return service.register(dto);
    }

    @GetMapping("/{id}")
    public UsersResponseDto getUser(@PathVariable Long id) {
        return service.searchUser(id);
    }

    @GetMapping
    public List<UsersResponseDto> getAllUsers() {
        return service.viewAllUsers();
    }

    @PutMapping
    public UsersResponseDto update(@RequestBody UsersUpdateRequestDto dto) {
        return service.updateUser(dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.deleteUser(id);
    }
}