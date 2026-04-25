package com._oscar_work.airtelsystem.controller;

import com._oscar_work.airtelsystem.model.Asset;
import com._oscar_work.airtelsystem.model.AssetSpecification;
import com._oscar_work.airtelsystem.repository.AssetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/assets")
public class AssetController {

    private final AssetRepository assetRepository;

    public AssetController(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    @GetMapping
    public String listAssets(Model model) {
        model.addAttribute("assets", assetRepository.findAll());
        return "asset/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        Asset asset = new Asset();
        asset.setSpecification(new AssetSpecification());
        model.addAttribute("asset", asset);
        return "asset/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        assetRepository.findById(id).ifPresent(asset -> {
            if (asset.getSpecification() == null) {
                asset.setSpecification(new AssetSpecification());
            }
            model.addAttribute("asset", asset);
        });
        return "asset/form";
    }

    @PostMapping("/save")
    public String saveAsset(@ModelAttribute Asset asset) {
        if (asset.getSpecification() == null) {
            asset.setSpecification(new AssetSpecification());
        }
        assetRepository.save(asset);
        return "redirect:/assets";
    }

    @GetMapping("/delete/{id}")
    public String deleteAsset(@PathVariable Long id) {
        assetRepository.deleteById(id);
        return "redirect:/assets";
    }

    @GetMapping("/view/{id}")
    public String viewAsset(@PathVariable Long id, Model model) {
        assetRepository.findById(id).ifPresent(asset -> model.addAttribute("asset", asset));
        return "asset/view";
    }
}
