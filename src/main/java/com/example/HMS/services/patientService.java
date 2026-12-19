package com.example.HMS.services;

import com.example.HMS.models.Patient;
import com.example.HMS.repository.patientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Service
public class patientService {
    @Autowired
    private final patientRepository patientRepository;

    private static  final Logger logger= LoggerFactory.getLogger(patientService.class);
    public patientService(patientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Page<Patient> getAllPatients(int page, int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            return patientRepository.findAll(pageable);
        }catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching all patients:{}", e.getMessage());
            return null;
        }


    }

    public Patient getPatientById(Long id){
        try{
            Optional<Patient> pat = patientRepository.findById(id);
            return pat.orElse(null);
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while fetching patient by id {}:{}", e.getMessage());
            return null;
        }
    }
    public Patient createPatient(Patient patient){
        try{
            patientRepository.save(patient);
            return patient;
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while creating patient {}:{}", e.getMessage());
            return null;
        }
    }
    public void deletePatient(Long id){
        try{
            logger.info("Deleting patient with id :{}",id);
            patientRepository.deleteById(id);
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while deleting patient {}:{}", e.getMessage());
        }
    }
    public Patient updatePatient(@PathVariable Long id, Patient updatedPatient){
        try{
            Optional<Patient> existingPatient= patientRepository.findById(id);
            if(existingPatient.isPresent()){
                Patient p= existingPatient.get();
                p.setName(updatedPatient.getName());
                p.setAge(updatedPatient.getAge());
                p.setGender(updatedPatient.getGender());
                patientRepository.save(p);
                return updatedPatient;
            }else{
                logger.error("Patient with Id{} not found", id);
                return null;
            }

        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while updating patient {}:{}", e.getMessage());
            return null;
        }
    }
}
