package com.example.backend.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.backend.Modal.Patient;
import com.example.backend.Repository.PatientRepository;
@Service 
public class PatientService {
    private final PatientRepository patientRepo;

      public PatientService(PatientRepository patientRepo){
        this.patientRepo=patientRepo;
      }
      public List<Patient> getAllStudents()
      {
        return patientRepo.findAll();
      }

      public Optional<Patient> getStudentById(Long id) {
        return patientRepo.findById(id);
    }

    public Patient addStudent(Patient student) {
        return patientRepo.save(student); 
    }

    public Optional<Patient> updateStudent(Long id, Patient newData) {
        return patientRepo.findById(id).map(existing -> {
            existing.setName(newData.getName());
            existing.setSpeciality(newData.getSpeciality());
            existing.setPhone_Number(newData.getPhone_Number());
            existing.setAvailable_Days(newData.getAvailable_Days());

            return patientRepo.save(existing);
        });
    }

    public boolean deleteStudent(Long id) {
        if (!patientRepo.existsById(id)) {
            return false;
        }
        patientRepo.deleteById(id);
        return true;
    }

}
