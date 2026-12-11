package com.example.backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.backend.Modal.Doctor;
import com.example.backend.Repository.DoctorRepository;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

	@Bean
	CommandLineRunner createAdmin(DoctorRepository doctorRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (!doctorRepository.existsByUsername("doctor")) {
				doctorRepository.save(new Doctor("doctor", passwordEncoder.encode("doctor123"), "DOCTOR"));
			}
		};
	}

}
