package com.hospital_management.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record DoctorRequest(
        @NotBlank(message = "Name is required") @Size(max = 100) String name,
        @NotBlank(message = "Specialization is required") @Size(max = 80) String specialization,
        @NotBlank(message = "Phone is required") @Pattern(regexp = "^[0-9+\\- ]{10,15}$", message = "Invalid phone number") String phone,
        @NotBlank(message = "Email is required") @Email(message = "Invalid email") String email,
        @NotNull(message = "Consultation fee is required") @DecimalMin(value = "0.0", message = "Fee cannot be negative") BigDecimal consultationFee,
        Boolean available
) {}
