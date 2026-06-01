package com.attendance.controller;

import org.springframework.format.annotation.DateTimeFormat;
import com.attendance.model.Attendance;
import com.attendance.model.User;
import com.attendance.service.AttendanceService;
import com.attendance.service.UserService;
import jakarta.servlet.http.HttpSession;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
public class DashboardController {

	@Autowired
    private  AttendanceService attendanceService;
	
	@Autowired
    private  UserService userService;
    
	
    /**
	 * @param attendanceService
	 * @param userService
	 */
	public DashboardController(AttendanceService attendanceService, UserService userService) {
		super();
		this.attendanceService = attendanceService;
		this.userService = userService;
	}

	private User getLoggedInUser(HttpSession session) {
        return (User) session.getAttribute("loggedInUser");
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = getLoggedInUser(session);
        if (user == null) return "redirect:/auth/login";

        // Refresh user from DB to get latest data
        user = userService.findById(user.getId()).orElse(user);
        session.setAttribute("loggedInUser", user);
        model.addAttribute("user", user);

        if (user.getRole() == User.Role.STUDENT) {
            List<Attendance> recent = attendanceService.getAttendanceByUser(user);
            double percentage = attendanceService.getAttendancePercentage(user);
            long presentDays = recent.stream().filter(a -> a.getStatus() == Attendance.Status.PRESENT).count();
            model.addAttribute("recentAttendance", recent.stream().limit(10).toList());
            model.addAttribute("attendancePercentage", String.format("%.1f", percentage));
            model.addAttribute("totalDays", recent.size());
            model.addAttribute("presentDays", presentDays);
            model.addAttribute("absentDays", recent.size() - presentDays);
        } else {
            List<Attendance> today = attendanceService.getTodayAttendance();
            List<User> students = userService.findAllStudents();
            model.addAttribute("todayAttendance", today);
            model.addAttribute("totalStudents", students.size());
            model.addAttribute("presentToday", today.stream()
                    .filter(a -> a.getStatus() == Attendance.Status.PRESENT).count());
            model.addAttribute("absentToday", today.stream()
                    .filter(a -> a.getStatus() == Attendance.Status.ABSENT).count());
        }
        return "attendance/dashboard";
    }

    @GetMapping("/attendance/mark")
    public String markAttendancePage(
            @RequestParam(required = false)  LocalDate date,
            HttpSession session, Model model) {

        User user = getLoggedInUser(session);
        if (user == null) return "redirect:/auth/login";
        if (user.getRole() == User.Role.STUDENT) return "redirect:/dashboard";

        if (date == null) date = LocalDate.now();
        List<User> students = userService.findAllStudents();
        List<Attendance> existing = attendanceService.getStudentAttendanceByDate(date);

        model.addAttribute("user", user);
        model.addAttribute("students", students);
        model.addAttribute("existingAttendance", existing);
        model.addAttribute("date", date);
        return "attendance/mark";
    }

    @PostMapping("/attendance/mark")
    public String submitAttendance(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(required = false) List<Long> presentIds,
            @RequestParam(required = false) String subject,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        User teacher = getLoggedInUser(session);
        if (teacher == null) return "redirect:/auth/login";
        
        // Prevent future dates
        if (date.isAfter(LocalDate.now())) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Future dates are not allowed.");
            return "redirect:/attendance/mark";
        }


        List<User> students = userService.findAllStudents();
        for (User student : students) {
            Attendance.Status status = (presentIds != null && presentIds.contains(student.getId()))
                    ? Attendance.Status.PRESENT
                    : Attendance.Status.ABSENT;
            attendanceService.markAttendance(student, date, status, subject, null, teacher);
        }
        redirectAttributes.addFlashAttribute("successMessage",
                "Attendance marked successfully for " + date);
        return "redirect:/dashboard";
    }

    @GetMapping("/attendance/history")
    public String attendanceHistory(
            HttpSession session,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            Model model) {

        User user = getLoggedInUser(session);
        if (user == null) return "redirect:/auth/login";
        

        List<Attendance> history = (from != null && to != null)
                ? attendanceService.getAttendanceByUserAndDateRange(user, from, to)
                : attendanceService.getAttendanceByUser(user);

        model.addAttribute("user", user);
        model.addAttribute("attendanceList", history);
        model.addAttribute("percentage", String.format("%.1f", attendanceService.getAttendancePercentage(user)));
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        return "attendance/history";
    }
}
