package com.hms.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.hms.model.Patient;
import com.hms.service.PatientService;

@RestController
@RequestMapping("/api/reception")
@CrossOrigin
public class ReceptionController {

    private final PatientService patientService;

    public ReceptionController(PatientService patientService) {
        this.patientService = patientService;
    }

    // Register a new patient
    @PostMapping("/patients")
    public Patient addPatient(@RequestBody Patient patient) {
        return patientService.addPatient(patient);
    }

    // Get all patients
    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    // Delete patient
    @DeleteMapping("/patients/{id}")
    public void deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
    }
}
