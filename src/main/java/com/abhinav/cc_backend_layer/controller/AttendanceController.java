package com.abhinav.cc_backend_layer.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abhinav.cc_backend_layer.model.AttendanceDTO;
import com.abhinav.cc_backend_layer.model.AttendanceRequest;
import com.abhinav.cc_backend_layer.model.Shift;
import com.abhinav.cc_backend_layer.model.Staff;
import com.abhinav.cc_backend_layer.repository.StaffRepository;
import com.abhinav.cc_backend_layer.service.AttendanceService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*") // Restrict to your frontend domain in production
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StaffRepository staffRepository;

    @GetMapping("/staff")
    public List<Staff> getActiveStaff() {
        return staffRepository.findByActiveTrue();
    }

    @GetMapping
    public List<AttendanceDTO> getMonthAttendance(
            @RequestParam int year,
            @RequestParam int month) {
        return attendanceService.getMonthlyLogs(year, month);
    }

    @PostMapping
    public AttendanceDTO saveAttendance(@RequestBody AttendanceRequest request) {
        return attendanceService.upsertAttendance(request);
    }
    
    @DeleteMapping
    public ResponseEntity<Void> clearAttendance(
            @RequestParam Long staffId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate logDate,
            @RequestParam Shift shift) {
        attendanceService.deleteAttendance(staffId, logDate, shift);
        return ResponseEntity.noContent().build();
    }
}