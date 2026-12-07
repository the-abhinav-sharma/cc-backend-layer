package com.abhinav.cc_backend_layer.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abhinav.cc_backend_layer.model.AttendanceDTO;
import com.abhinav.cc_backend_layer.model.AttendanceLog;
import com.abhinav.cc_backend_layer.model.AttendanceRequest;
import com.abhinav.cc_backend_layer.model.Shift;
import com.abhinav.cc_backend_layer.model.Staff;
import com.abhinav.cc_backend_layer.repository.AttendanceRepository;
import com.abhinav.cc_backend_layer.repository.StaffRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final StaffRepository staffRepo;

    public List<AttendanceDTO> getMonthlyLogs(int year, int month) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
        return attendanceRepo.findByLogDateBetween(start, end)
                .stream()
                .map(AttendanceDTO::fromEntity)
                .toList();
    }

    @Transactional
    public AttendanceDTO upsertAttendance(AttendanceRequest req) {
        Staff staff = staffRepo.findById(req.staffId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid staff ID"));

        AttendanceLog log = attendanceRepo
                .findByStaffIdAndLogDateAndShift(req.staffId(), req.logDate(), req.shift())
                .orElseGet(() -> {
                    AttendanceLog newLog = new AttendanceLog();
                    newLog.setStaff(staff);
                    newLog.setLogDate(req.logDate());
                    newLog.setShift(req.shift());
                    return newLog;
                });

        log.setStatus(req.status());
        log.setNotes(req.notes());
        return AttendanceDTO.fromEntity(attendanceRepo.save(log));
    }
    
    @Transactional
    public void deleteAttendance(Long staffId, LocalDate logDate, Shift shift) {
        attendanceRepo.findByStaffIdAndLogDateAndShift(staffId, logDate, shift)
                .ifPresent(attendanceRepo::delete);
    }
}