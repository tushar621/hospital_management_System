package com.hospital_management.dto;

import com.hospital_management.entity.Gender;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record PatientResponse(
        Long id, String firstName, String lastName, Gender gender, LocalDate dateOfBirth,
        int age, String phone, String email, String address, String bloodGroup, LocalDateTime createdAt
) {}
