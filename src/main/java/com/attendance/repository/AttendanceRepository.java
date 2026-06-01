package com.attendance.repository;

import com.attendance.model.Attendance;
import com.attendance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByUserOrderByDateDesc(User user);

    List<Attendance> findByDateOrderByUserFullNameAsc(LocalDate date);

    Optional<Attendance> findByUserAndDate(User user, LocalDate date);

    List<Attendance> findByUserAndDateBetweenOrderByDateDesc(User user, LocalDate start, LocalDate end);

    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.user = :user AND a.status = 'PRESENT'")
    long countPresentByUser(@Param("user") User user);

    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.user = :user")
    long countTotalByUser(@Param("user") User user);

    @Query("SELECT a FROM Attendance a WHERE a.date = :date AND a.user.role = 'STUDENT' ORDER BY a.user.fullName")
    List<Attendance> findStudentAttendanceByDate(@Param("date") LocalDate date);

    boolean existsByUserAndDate(User user, LocalDate date);
}
