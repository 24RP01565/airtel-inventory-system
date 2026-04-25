package com._oscar_work.airtelsystem.controller;

import com._oscar_work.airtelsystem.model.IssueReturn;
import com._oscar_work.airtelsystem.repository.AssetRepository;
import com._oscar_work.airtelsystem.repository.EmployeeRepository;
import com._oscar_work.airtelsystem.repository.IssueReturnRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/issue-returns")
public class IssueReturnController {

    private final IssueReturnRepository issueReturnRepository;
    private final AssetRepository assetRepository;
    private final EmployeeRepository employeeRepository;

    public IssueReturnController(IssueReturnRepository issueReturnRepository, AssetRepository assetRepository, EmployeeRepository employeeRepository) {
        this.issueReturnRepository = issueReturnRepository;
        this.assetRepository = assetRepository;
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    public String listIssueReturns(Model model) {
        model.addAttribute("issueReturns", issueReturnRepository.findAll());
        return "issueReturn/list";
    }

    @GetMapping("/new")
    public String showIssueForm(Model model) {
        model.addAttribute("issueReturn", new IssueReturn());
        model.addAttribute("assets", assetRepository.findAll());
        model.addAttribute("employees", employeeRepository.findAll());
        return "issueReturn/form";
    }

    @PostMapping("/save")
    public String saveIssueReturn(@ModelAttribute IssueReturn issueReturn) {
        issueReturnRepository.save(issueReturn);
        return "redirect:/issue-returns";
    }
}
