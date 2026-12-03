package com.example.bai2.service;

import com.example.bai2.dto.CustomerLoginDTO;
import com.example.bai2.dto.CustomerRequestDTO;
import com.example.bai2.dto.CustomerResponseDTO;
import com.example.bai2.entity.Customer;
import com.example.bai2.exception.EmailAlreadyExistsException;
import com.example.bai2.exception.InvalidCredentialsException;
import com.example.bai2.exception.ResourceNotFoundException;
import com.example.bai2.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    // Đăng ký khách hàng
    public CustomerResponseDTO register(CustomerRequestDTO request) {

        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "Email already exists"
            );
        }

        Customer customer = Customer.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        Customer savedCustomer = customerRepository.save(customer);

        return convertToResponse(savedCustomer);
    }

    // Tìm khách hàng theo ID
    public CustomerResponseDTO getById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with id: " + id
                        )
                );

        return convertToResponse(customer);
    }

    // Đăng nhập
    public CustomerResponseDTO login(CustomerLoginDTO request) {

        Customer customer = customerRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "email or password incorrect"
                        )
                );

        if (!passwordEncoder.matches(
                request.getPassword(),
                customer.getPassword())) {

            throw new InvalidCredentialsException(
                    "email or password incorrect"
            );
        }

        return convertToResponse(customer);
    }

    // Chuyển Entity thành Response DTO
    private CustomerResponseDTO convertToResponse(Customer customer) {

        return CustomerResponseDTO.builder()
                .id(customer.getId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .build();
    }
}

