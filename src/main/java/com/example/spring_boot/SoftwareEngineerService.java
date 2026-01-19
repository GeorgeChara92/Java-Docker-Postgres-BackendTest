package com.example.spring_boot;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftwareEngineerService {
    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<SoftwareEnginner> getSoftwareEnginners(){
        return softwareEngineerRepository.findAll();
    }

    public void insertSoftwareEnginner(SoftwareEnginner softwareEnginner) {
        softwareEngineerRepository.save(softwareEnginner);
    }

    public SoftwareEnginner getSoftwareEnginnersById(Integer id) {
        return  softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(
                        id + " not found"));
    }
}
