package com.example.HMS.services;
import com.example.HMS.models.Appointment;
import com.example.HMS.models.Patient;
import com.example.HMS.repository.appointmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class appointmentService {
    @Autowired
    private final appointmentRepository appointmentRepository;

    private static  final Logger logger= LoggerFactory.getLogger(patientService.class);

    public appointmentService(appointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public List<Appointment> getAllAppointments(){
        try{
            return appointmentRepository.findAll();
        }catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching all appointments :{}", e.getMessage());
            return null;
        }


//        return appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(Long id){
        try{
            Optional<Appointment> appoint = appointmentRepository.findById(id);
            return appoint.orElse(null);
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while fetching appointment by id {}:{}", e.getMessage());
            return null;
        }
    }
    public Appointment createAppointment(Appointment appointment){
        try{
            appointmentRepository.save(appointment);
            return appointment;
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while creating appointment {}:{}", e.getMessage());
            return null;
        }
    }
    public void deleteAppointment(Long id){
        try{
            logger.info("Deleting appointment with id :{}",id);
            appointmentRepository.deleteById(id);
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while deleting appointment {}:{}", e.getMessage());
        }
    }
    public Appointment updateAppointment(Long id, Appointment updatedAppointment){
        try{
            Optional<Appointment> existingAppointment= appointmentRepository.findById(id);
            if(existingAppointment.isPresent()) {
                Appointment a = existingAppointment.get();
                a.setPatientId(updatedAppointment.getPatientId());
                a.setDoctorId(updatedAppointment.getDoctorId());
                a.setDate(updatedAppointment.getDate());
                appointmentRepository.save(a);
                return updatedAppointment;
            } else{
                logger.error("Appointment with Id{} not found", id);
                return null;
            }
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while updating patient {}:{}", e.getMessage());
            return null;
        }
    }
}
