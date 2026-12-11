package com.example.backend.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.Modal.Patient;
import  com.example.backend.Services.PatientService;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")

public class PatientController {
    
    private final PatientService patientservice;

    public PatientController(PatientService patientservice) {
        this.patientservice = patientservice;
    }

    @GetMapping("/students")
    public ResponseEntity<List<Patient>> getAllStudents() {
        return ResponseEntity.ok(patientservice.getAllStudents());
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Patient> getStudentById(@PathVariable Long id) {
        return patientservice.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/students")
    public ResponseEntity<Patient> addStudent(@RequestBody Patient patient) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientservice.addStudent(patient));
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<Patient> updateStudent(@PathVariable Long id, @RequestBody Patient patient) {
        return patientservice.updateStudent(id, patient)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        if (patientservice.deleteStudent(id)) {
            return ResponseEntity.ok("Patient detail deleted");
        }
        return ResponseEntity.notFound().build();
    } 

}
