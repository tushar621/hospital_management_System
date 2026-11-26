package com.hospital_management.dto;

import java.math.BigDecimal;

public record DoctorResponse(
        Long id, String name, String specialization, String phone, String email,
        BigDecimal consultationFee, boolean available
) {}
