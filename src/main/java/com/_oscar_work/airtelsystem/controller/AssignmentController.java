package com._oscar_work.airtelsystem.controller;

import com._oscar_work.airtelsystem.model.Assignment;
import com._oscar_work.airtelsystem.model.Asset;
import com._oscar_work.airtelsystem.model.Employee;
import com._oscar_work.airtelsystem.repository.AssignmentRepository;
import com._oscar_work.airtelsystem.repository.AssetRepository;
import com._oscar_work.airtelsystem.repository.EmployeeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/assignments")
public class AssignmentController {

    private final AssignmentRepository assignmentRepository;
    private final AssetRepository assetRepository;
    private final EmployeeRepository employeeRepository;

    public AssignmentController(AssignmentRepository assignmentRepository, AssetRepository assetRepository, EmployeeRepository employeeRepository) {
        this.assignmentRepository = assignmentRepository;
        this.assetRepository = assetRepository;
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    public String listAssignments(Model model) {
        model.addAttribute("assignments", assignmentRepository.findAll());
        return "assignment/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("assignment", new Assignment());
        model.addAttribute("assets", assetRepository.findAll());
        model.addAttribute("employees", employeeRepository.findAll());
        return "assignment/form";
    }

    @PostMapping("/save")
    public String saveAssignment(@ModelAttribute Assignment assignment) {
        assignmentRepository.save(assignment);
        return "redirect:/assignments";
    }
}
