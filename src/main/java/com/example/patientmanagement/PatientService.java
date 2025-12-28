package com.example.patientmanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientService {

  @Autowired
  private PatientRepository repository;

  public List<Patient> getAllPatients() {
    return repository.findAll();
  }

  public Patient getPatientById(Long id) {
    return repository.findById(id).orElse(null);
  }

  public Patient savePatient(Patient patient) {
    return repository.save(patient);
  }

  public void deletePatient(Long id) {
    repository.deleteById(id);
  }
}