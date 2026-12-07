package com.abhinav.cc_backend_layer.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhinav.cc_backend_layer.model.AttendanceLog;
import com.abhinav.cc_backend_layer.model.Shift;

public interface AttendanceRepository extends JpaRepository<AttendanceLog, Long> {
    List<AttendanceLog> findByLogDateBetween(LocalDate startDate, LocalDate endDate);
    Optional<AttendanceLog> findByStaffIdAndLogDateAndShift(Long staffId, LocalDate logDate, Shift shift);
}