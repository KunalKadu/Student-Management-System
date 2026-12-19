
package com.example.HMS.controllers;

import com.example.HMS.models.Doctor;
import com.example.HMS.services.doctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Doctor")
public class doctorController {

    private final doctorService doctorService;

    public doctorController(doctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/getAllDoctors")
    public List<Doctor> getAllDoctor() {
        return doctorService.getAllDoctors();
    }

    @PostMapping("/addDoctor")
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/getDoctorById/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        return doctorService.getDoctorById(id);
    }

    @DeleteMapping("/deleteDoctor/{id}")
    public void deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
    }

    @PutMapping("/updateDoctor/{id}")
    public void updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor doctor) {
        doctorService.updateDoctor(id, doctor);
    }
}
