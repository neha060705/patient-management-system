package com.example.patientmanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/patients")
@CrossOrigin(origins = "*")
public class PatientController {

  @Autowired
  private PatientService service;

  @GetMapping
  public List<Patient> getAllPatients() {
    return service.getAllPatients();
  }

  @GetMapping("/{id}")
  public Patient getPatientById(@PathVariable Long id) {
    return service.getPatientById(id);
  }

  @PostMapping
  public Patient createPatient(@RequestBody Patient patient) {
    return service.savePatient(patient);
  }

  @PutMapping("/{id}")
  public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
    patient.setId(id);
    return service.savePatient(patient);
  }

  @DeleteMapping("/{id}")
  public void deletePatient(@PathVariable Long id) {
    service.deletePatient(id);
  }
}