package com.project.user.management.service;

import java.util.List;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.user.management.dto.*;
import com.project.user.management.entity.Users;
import com.project.user.management.repository.UsersRepository;

@Service
public class UsersServiceImplementation implements UsersService {

    private final UsersRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UsersServiceImplementation(UsersRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String register(UsersRequestDto userDto) {

        if (repo.existsByUsername(userDto.getUsername())) {
            return "Username already exists";
        }

        if (repo.existsByEmail(userDto.getEmail())) {
            return "Email already exists";
        }

        if (repo.existsByMobile(userDto.getMobile())) {
            return "Mobile already exists";
        }

        Users user = new Users();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setMobile(userDto.getMobile());
        user.setDob(userDto.getDob());
        user.setGender(userDto.getGender());
        user.setAddress(userDto.getAddress());
        user.setDpUrl(userDto.getDpUrl());

        repo.save(user);

        return "User Registered Successfully";
    }

    @Override
    public UsersResponseDto searchUser(Long id) {
        Users user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return mapToDto(user);
    }

    @Override
    public List<UsersResponseDto> viewAllUsers() {
        return repo.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public UsersResponseDto updateUser(UsersUpdateRequestDto dto) {

        Users user = repo.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setMobile(dto.getMobile());
        user.setDob(dto.getDob());
        user.setGender(dto.getGender());
        user.setAddress(dto.getAddress());
        user.setDpUrl(dto.getDpUrl());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        return mapToDto(repo.save(user));
    }

    @Override
    public String deleteUser(Long id) {
        if (!repo.existsById(id)) {
            return "User not found";
        }

        repo.deleteById(id);
        return "User deleted successfully";
    }

    private UsersResponseDto mapToDto(Users user) {
        UsersResponseDto dto = new UsersResponseDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setMobile(user.getMobile());
        dto.setDob(user.getDob());
        dto.setGender(user.getGender());
        dto.setAddress(user.getAddress());
        dto.setDpUrl(user.getDpUrl());
        return dto;
    }
}