package com.example.spring_boot;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("apis/v1/software-engineers/engineers")
public class SoftwareEnginnerController {

    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEnginnerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public List<SoftwareEnginner> getEngineers() {
        return softwareEngineerService.getSoftwareEnginners();
    }

    @GetMapping("{id}")
    public SoftwareEnginner getEngineersById(
            @PathVariable Integer id
    ) {
        return softwareEngineerService.getSoftwareEnginnersById(id);
    }

    @PostMapping
    public void addNewSoftwareEngineer(
            @RequestBody SoftwareEnginner softwareEnginner
    ) {
        softwareEngineerService.insertSoftwareEnginner(softwareEnginner);
    }
}


