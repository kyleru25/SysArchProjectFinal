package com.example.demo.Controller;

import java.util.Collections;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.Model.Admin;
import com.example.demo.Model.ClinicalInstructor;
import com.example.demo.Model.DutyPlace;
import com.example.demo.Service.AdminMainPageService;
import com.example.demo.Service.DutyAssignmentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminPageController {

    private final AdminMainPageService service;
    private final DutyAssignmentService dutyAssignmentService;

    public AdminPageController(AdminMainPageService service, DutyAssignmentService dutyAssignmentService) {
        this.service = service;
        this.dutyAssignmentService = dutyAssignmentService;
    }

    @GetMapping("/adminMainPage")
    public String adminMainPage(HttpSession session, Model model) {
        Admin admin = (Admin) session.getAttribute("loggedInAdmin");

        if (admin == null) {
            return "redirect:/";
        }

        model.addAttribute("loggedInAdmin", admin);

        try {
            model.addAttribute("students", service.getAllStudents());
            model.addAttribute("totalStudents", service.getAllStudents().size());
        } catch (Exception e) {
            model.addAttribute("students", Collections.emptyList());
            model.addAttribute("totalStudents", 0);
        }

        try {
            model.addAttribute("dutyPlaces", service.getAllDutyPlaces());
        } catch (Exception e) {
            model.addAttribute("dutyPlaces", Collections.emptyList());
        }

        try {
            model.addAttribute("clinicalInstructors", service.getAlClinicalInstructors());
            model.addAttribute("totalClinicalInstructors", service.getAlClinicalInstructors().size());
        } catch (Exception e) {
            model.addAttribute("clinicalInstructors", Collections.emptyList());
            model.addAttribute("totalClinicalInstructors", 0);
        }

        try {
            model.addAttribute("sections", service.getAllSections());
            model.addAttribute("clusters", service.getAllClusters());
            model.addAttribute("activeClusterCount", service.getAllClusters().size());
        } catch (Exception e) {
            model.addAttribute("sections", Collections.emptyList());
            model.addAttribute("clusters", Collections.emptyList());
            model.addAttribute("activeClusterCount", 0);
        }

        model.addAttribute("assignedDutyCount", service.getAssignedDutyCount());
        model.addAttribute("adminProfileImageUrl", null);

        return "AdminMainPage";
    }

    @PostMapping("/adminMainPage")
    public String addDutyPlace(@ModelAttribute DutyPlace dutyPlace, RedirectAttributes redirectAttributes) {
        try {
            service.addDutyPlace(
                dutyPlace.getDutyPlaceType(),
                dutyPlace.getDutyPlaceName(),
                dutyPlace.getDutyPlaceAddress()
            );
            redirectAttributes.addFlashAttribute("success", "Duty place added successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/adminMainPage";
    }

    @PostMapping("/admin/clusters/create")
    public String createClusterSetup(@RequestParam Integer yearLevel,
                                     @RequestParam String sectionName,
                                     RedirectAttributes redirectAttributes) {
        try {
            service.createSectionWithFourClusters(yearLevel, sectionName);
            redirectAttributes.addFlashAttribute("success", "Section created with 4 clusters.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/adminMainPage";
    }

    @PostMapping("/admin/assign-duty")
    public String assignDuty(@RequestParam String selectedDates,
                             @RequestParam String dutyShift,
                             @RequestParam String dutyPlace,
                             @RequestParam String dutyAddress,
                             @RequestParam String reportingTime,
                             @RequestParam String endTime,
                             @RequestParam Integer ciLicenseNumber,
                             @RequestParam Integer clusterId,
                             RedirectAttributes redirectAttributes) {
        try {
            dutyAssignmentService.assignDuty(selectedDates, dutyShift, dutyPlace, dutyAddress, reportingTime, endTime, ciLicenseNumber, clusterId);
            redirectAttributes.addFlashAttribute("success", "Duty assignment saved successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/adminMainPage";
    }

    @GetMapping("/admin/available-cis")
    @ResponseBody
    public ResponseEntity<List<ClinicalInstructor>> availableClinicalInstructors(@RequestParam(required = false) String selectedDates) {
        return ResponseEntity.ok(dutyAssignmentService.getAvailableClinicalInstructors(selectedDates));
    }
}
