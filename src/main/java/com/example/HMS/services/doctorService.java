
package com.example.HMS.services;

import com.example.HMS.models.Doctor;
import com.example.HMS.repository.doctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class doctorService {

    private final doctorRepository doctorRepository;

    private static final Logger logger =
            LoggerFactory.getLogger(doctorService.class);

    public doctorService(doctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> getAllDoctors() {
        logger.info("Fetching all doctors");

        List<Doctor> doctors = doctorRepository.findAll();

        logger.info("Total doctors found: {}", doctors.size());

        return doctors;
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public void deleteDoctor(Long id) {
        logger.info("Deleting doctor with id: {}", id);
        doctorRepository.deleteById(id);
    }

    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {

        Optional<Doctor> existingDoctor =
                doctorRepository.findById(id);

        if (existingDoctor.isPresent()) {

            Doctor doctor = existingDoctor.get();

            doctor.setName(updatedDoctor.getName());
            doctor.setSpeciality(updatedDoctor.getSpeciality());

            return doctorRepository.save(doctor);

        } else {
            logger.error("Doctor with ID {} not found", id);
            return null;
        }
    }
}
