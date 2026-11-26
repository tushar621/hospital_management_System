package com.hospital_management.dto;

import com.hospital_management.entity.AppointmentStatus;
import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id, Long patientId, String patientName, Long doctorId, String doctorName,
        String specialization, LocalDateTime appointmentDateTime, AppointmentStatus status,
        String reason, String notes
) {}
