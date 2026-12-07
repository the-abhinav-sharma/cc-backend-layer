package com.abhinav.cc_backend_layer.model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public record AttendanceRequest(
        @NotNull(message = "staffId is required") Long staffId,
        @NotNull(message = "logDate is required") LocalDate logDate,
        @NotNull(message = "shift is required") Shift shift,
        @NotNull(message = "status is required") AttendanceStatus status,
        String notes
) {}