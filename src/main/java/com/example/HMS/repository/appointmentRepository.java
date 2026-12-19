package com.example.HMS.repository;

import com.example.HMS.models.Appointment;
import com.example.HMS.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface appointmentRepository extends JpaRepository<Appointment, Long> {
}
