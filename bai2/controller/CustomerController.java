package com.example.bai2.controller;

import com.example.bai2.dto.CustomerLoginDTO;
import com.example.bai2.dto.CustomerRequestDTO;
import com.example.bai2.dto.CustomerResponseDTO;
import com.example.bai2.service.CustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    // Đăng ký
    @PostMapping("/register")
    public ResponseEntity<CustomerResponseDTO> register(
            @Valid @RequestBody CustomerRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customerService.register(request));
    }

    // Tìm khách hàng theo ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(customerService.getById(id));
    }

    // Đăng nhập
    @PutMapping("/login")
    public ResponseEntity<CustomerResponseDTO> login(
            @Valid @RequestBody CustomerLoginDTO request) {

        return ResponseEntity.ok(customerService.login(request));
    }
}
