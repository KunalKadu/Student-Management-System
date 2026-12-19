package com.example.HMS.controllers;

import com.example.HMS.models.Appointment;
import com.example.HMS.services.appointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointment")
public class appointmentController {
    private final appointmentService appointmentService;

    public appointmentController(appointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/getAllAppointements")
    public List<Appointment> getAllAppointment(){
        return appointmentService.getAllAppointments();
//        return service.getAllAppointment();
    }

    @PostMapping("/addAppointment")
    public Appointment createPatient(@RequestBody Appointment appointment){
        return appointmentService.createAppointment(appointment);
//        return service.addAppointment(appointment);
    }

    @GetMapping("/getAppointmentById/{id}")
    public Appointment getAppointmentById(@PathVariable Long id){
        return appointmentService.getAppointmentById(id);
    }
    @DeleteMapping("/deleteAppointment/{id}")
    public void deleteAppointment(@PathVariable Long id){
        appointmentService.deleteAppointment(id);
    }

    @PutMapping("/updateAppointment/{id}")
    public void updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment){
appointmentService.updateAppointment(id, appointment);
    }
}
