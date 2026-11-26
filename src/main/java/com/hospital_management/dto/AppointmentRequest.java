package com.hospital_management.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotNull(message = "Patient id is required") Long patientId,
        @NotNull(message = "Doctor id is required") Long doctorId,
        @NotNull(message = "Appointment date/time is required") @Future(message = "Appointment must be in the future") LocalDateTime appointmentDateTime,
        @Size(max = 255) String reason,
        @Size(max = 500) String notes
) {}
