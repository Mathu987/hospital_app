package com.example.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.backend.Modal.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long>{

    
} 
