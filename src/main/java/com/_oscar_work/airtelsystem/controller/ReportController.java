package com._oscar_work.airtelsystem.controller;

import com._oscar_work.airtelsystem.repository.AssetRepository;
import com._oscar_work.airtelsystem.repository.AssignmentRepository;
import com._oscar_work.airtelsystem.repository.IssueReturnRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final AssetRepository assetRepository;
    private final AssignmentRepository assignmentRepository;
    private final IssueReturnRepository issueReturnRepository;

    public ReportController(AssetRepository assetRepository, AssignmentRepository assignmentRepository, IssueReturnRepository issueReturnRepository) {
        this.assetRepository = assetRepository;
        this.assignmentRepository = assignmentRepository;
        this.issueReturnRepository = issueReturnRepository;
    }

    @GetMapping
    public String report(Model model) {
        model.addAttribute("assets", assetRepository.findAll());
        model.addAttribute("assignments", assignmentRepository.findAll());
        model.addAttribute("issues", issueReturnRepository.findAll());
        return "report/report";
    }
}
