package com.attendance.service;

import com.attendance.model.Attendance;
import com.attendance.model.User;
import com.attendance.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {

	@Autowired
    private  AttendanceRepository attendanceRepository;

    public Attendance markAttendance(User user, LocalDate date, Attendance.Status status,
                                     String subject, String remarks, User markedBy) {
        Optional<Attendance> existing = attendanceRepository.findByUserAndDate(user, date);
        Attendance attendance = existing.orElse(new Attendance());

        attendance.setUser(user);
        attendance.setDate(date);
        attendance.setStatus(status);
        attendance.setSubject(subject);
        attendance.setRemarks(remarks);
        attendance.setMarkedBy(markedBy);

        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAttendanceByUser(User user) {
        return attendanceRepository.findByUserOrderByDateDesc(user);
    }

    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByDateOrderByUserFullNameAsc(date);
    }

    public List<Attendance> getAttendanceByUserAndDateRange(User user, LocalDate start, LocalDate end) {
        return attendanceRepository.findByUserAndDateBetweenOrderByDateDesc(user, start, end);
    }

    public double getAttendancePercentage(User user) {
        long total = attendanceRepository.countTotalByUser(user);
        if (total == 0) return 0.0;
        long present = attendanceRepository.countPresentByUser(user);
        return (double) present / total * 100;
    }

    public Optional<Attendance> findByUserAndDate(User user, LocalDate date) {
        return attendanceRepository.findByUserAndDate(user, date);
    }

    public List<Attendance> getTodayAttendance() {
        return attendanceRepository.findByDateOrderByUserFullNameAsc(LocalDate.now());
    }

    public List<Attendance> getStudentAttendanceByDate(LocalDate date) {
        return attendanceRepository.findStudentAttendanceByDate(date);
    }
}
