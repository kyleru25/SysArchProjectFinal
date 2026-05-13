package com.example.demo.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.Model.ClinicalInstructor;
import com.example.demo.Model.Student;
import com.example.demo.Service.ClinicalInstructorAttendanceDutyView;
import com.example.demo.Service.ClinicalInstructorDutyScheduleView;
import com.example.demo.Service.DutyAssignmentService;
import com.example.demo.Service.StudentDutyScheduleView;

import jakarta.servlet.http.HttpSession;

@Controller
public class MainPageController {
    private final DutyAssignmentService dutyAssignmentService;

    public MainPageController(DutyAssignmentService dutyAssignmentService) {
        this.dutyAssignmentService = dutyAssignmentService;
    }

    @GetMapping("/mainPage")
    public String studentMainPage(HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/";
        }

        List<StudentDutyScheduleView> schedules = dutyAssignmentService.getStudentDutySchedules(student);
        int absenceCount = dutyAssignmentService.countStudentAbsences(student);
        int dutyExtensionDays = dutyAssignmentService.countStudentDutyExtensions(student);
        int completedDutyDays = dutyAssignmentService.countStudentPresentDuties(student);
        int baseRequiredDutyDays = 14;
        int totalRequiredDutyDays = baseRequiredDutyDays + dutyExtensionDays;
        int remainingDutyDays = Math.max(0, totalRequiredDutyDays - completedDutyDays);

        model.addAttribute("loggedInStudent", student);
        model.addAttribute("studentDutySchedules", schedules);
        model.addAttribute("absenceCount", absenceCount);
        model.addAttribute("completedDutyDays", completedDutyDays);
        model.addAttribute("remainingDutyDays", remainingDutyDays);
        model.addAttribute("requiredDutyDays", baseRequiredDutyDays);
        model.addAttribute("baseRequiredDutyDays", baseRequiredDutyDays);
        model.addAttribute("totalRequiredDutyDays", totalRequiredDutyDays);
        model.addAttribute("dutyExtensionDays", dutyExtensionDays);
        model.addAttribute("extensionMultiplier", DutyAssignmentService.EXTENSION_DAYS_PER_ABSENCE);

        if (!schedules.isEmpty()) {
            StudentDutyScheduleView firstDuty = schedules.get(0);
            model.addAttribute("assignedDutyDate", firstDuty.getDate());
            model.addAttribute("assignedDutyPlace", firstDuty.getPlace());
            model.addAttribute("assignedDutyAddress", firstDuty.getAddress());
            model.addAttribute("assignedShift", firstDuty.getShift());
            model.addAttribute("assignedReportingTime", firstDuty.getReportingTime());
            model.addAttribute("assignedEndTime", firstDuty.getEndTime());
            model.addAttribute("assignedClinicalInstructor", firstDuty.getClinicalInstructor());
        }

        return "MainPage";
    }

    @GetMapping("/ciMainPage")
    public String ciMainPage(HttpSession session, Model model) {
        ClinicalInstructor ci = (ClinicalInstructor) session.getAttribute("loggedInCI");

        if (ci == null) {
            return "redirect:/";
        }

        List<ClinicalInstructorDutyScheduleView> schedules = dutyAssignmentService.getClinicalInstructorDutySchedules(ci);
        List<ClinicalInstructorAttendanceDutyView> attendanceSheets = dutyAssignmentService.getClinicalInstructorAttendanceSheets(ci);

        model.addAttribute("loggedInCI", ci);
        model.addAttribute("ciDutySchedules", schedules);
        model.addAttribute("ciAttendanceSheets", attendanceSheets);
        model.addAttribute("assignedDutyCount", schedules.size());
        model.addAttribute("completedDutyCount", schedules.stream()
                .filter(schedule -> "COMPLETED".equalsIgnoreCase(schedule.getStatus()))
                .count());
        model.addAttribute("upcomingDutyCount", schedules.stream()
                .filter(schedule -> !"COMPLETED".equalsIgnoreCase(schedule.getStatus()))
                .count());

        if (!schedules.isEmpty()) {
            ClinicalInstructorDutyScheduleView firstDuty = schedules.get(0);
            model.addAttribute("assignedDutyDate", firstDuty.getDate());
            model.addAttribute("assignedDutyPlace", firstDuty.getPlace());
            model.addAttribute("assignedDutyAddress", firstDuty.getAddress());
            model.addAttribute("assignedShift", firstDuty.getShift());
            model.addAttribute("assignedReportingTime", firstDuty.getReportingTime());
            model.addAttribute("assignedEndTime", firstDuty.getEndTime());
            model.addAttribute("assignedSectionCluster", firstDuty.getSectionClusterLabel());
            model.addAttribute("assignedNumberOfStudents", firstDuty.getNumberOfStudents());
        }

        return "CIMainFrame";
    }

    @PostMapping("/ciMainPage/attendance")
    public String markStudentAttendance(HttpSession session,
                                        @RequestParam("dutyId") Integer dutyId,
                                        @RequestParam(value = "studentIds", required = false) List<Integer> studentIds,
                                        @RequestParam(value = "absentStudentIds", required = false) List<Integer> absentStudentIds,
                                        RedirectAttributes redirectAttributes) {
        ClinicalInstructor ci = (ClinicalInstructor) session.getAttribute("loggedInCI");

        if (ci == null) {
            return "redirect:/";
        }

        try {
            dutyAssignmentService.markStudentAttendance(ci, dutyId, studentIds, absentStudentIds);
            redirectAttributes.addFlashAttribute("attendanceSuccess", "Attendance saved. Student absence counts were updated.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("attendanceError", e.getMessage());
        }

        return "redirect:/ciMainPage";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
