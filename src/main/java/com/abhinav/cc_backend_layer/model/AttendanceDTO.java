package com.abhinav.cc_backend_layer.model;

import java.time.LocalDate;

public record AttendanceDTO(
        Long id,
        Long staffId,
        String staffName,
        LocalDate logDate,
        Shift shift,
        AttendanceStatus status,
        String notes
) {
    public static AttendanceDTO fromEntity(AttendanceLog entity) {
        return new AttendanceDTO(
                entity.getId(),
                entity.getStaff().getId(),
                entity.getStaff().getName(),
                entity.getLogDate(),
                entity.getShift(),
                entity.getStatus(),
                entity.getNotes()
        );
    }
}