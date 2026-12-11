package com.example.backend.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.Modal.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{

    Optional<Doctor> findByUsername(String username);

    boolean existsByUsername(String username);
} 