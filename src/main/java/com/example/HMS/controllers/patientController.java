package com.example.HMS.controllers;


import com.example.HMS.models.Patient;
import com.example.HMS.services.patientService;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
//this api/v1 is only URl that we have used just to understand the version of API
//If in future we build better controller for patients then we can simple write its
//path as api/v2/
public class patientController {

    @Autowired
    private patientService patientService;

    @GetMapping("/getAllPatients")
    public Page<Patient> getAllPatients(@RequestParam (defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "2") int size){
        return patientService.getAllPatients(page,size);
    }

    @PostMapping("/addPatient")
    public Patient createPatient(@RequestBody Patient patient){

        return patientService.createPatient(patient);
    }

@GetMapping("/getPatientById/{id}")
    public Patient getPatientById(@PathVariable Long id){
        return patientService.getPatientById(id);

    }
    @DeleteMapping("/deletePatient/{id}")
    public void deletePatient(@PathVariable Long id){
        patientService.deletePatient(id);
    }

    @PutMapping("/updatePatient/{id}")
    public void updatePatient(@PathVariable Long id, @RequestBody Patient patient){
        patientService.updatePatient(id, patient);
    }

}
