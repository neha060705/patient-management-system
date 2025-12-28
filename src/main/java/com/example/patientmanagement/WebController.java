package com.example.patientmanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

  @Autowired
  private PatientService service;

  @GetMapping("/")
  public String index(Model model) {
    model.addAttribute("patients", service.getAllPatients());
    return "index";
  }

  @PostMapping("/add")
  public String addPatient(@ModelAttribute Patient patient) {
    service.savePatient(patient);
    return "redirect:/";
  }

  @GetMapping("/edit/{id}")
  public String editPatient(@PathVariable Long id, Model model) {
    Patient patient = service.getPatientById(id);
    model.addAttribute("patient", patient);
    return "edit";
  }

  @PostMapping("/update/{id}")
  public String updatePatient(@PathVariable Long id, @ModelAttribute Patient patient) {
    patient.setId(id);
    service.savePatient(patient);
    return "redirect:/";
  }

  @GetMapping("/delete/{id}")
  public String deletePatient(@PathVariable Long id) {
    service.deletePatient(id);
    return "redirect:/";
  }
}