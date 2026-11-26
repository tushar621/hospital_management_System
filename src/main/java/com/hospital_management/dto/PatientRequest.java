package com.hospital_management.dto;

import com.hospital_management.entity.Gender;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record PatientRequest(
        @NotBlank(message = "First name is required") @Size(max = 60) String firstName,
        @NotBlank(message = "Last name is required") @Size(max = 60) String lastName,
        @NotNull(message = "Gender is required") Gender gender,
        @NotNull(message = "Date of birth is required") @Past(message = "Date of birth must be in the past") LocalDate dateOfBirth,
        @NotBlank(message = "Phone is required") @Pattern(regexp = "^[0-9+\\- ]{10,15}$", message = "Invalid phone number") String phone,
        @NotBlank(message = "Email is required") @Email(message = "Invalid email") String email,
        @Size(max = 255) String address,
        @Pattern(regexp = "^(A|B|AB|O)[+-]$", message = "Blood group must be like A+, O-, AB+") String bloodGroup
) {}
