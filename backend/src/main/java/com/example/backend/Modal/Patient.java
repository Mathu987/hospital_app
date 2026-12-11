package com.example.backend.Modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name ="patient")
public class Patient {
 @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String Name;
    private String Speciality;
    private long Phone_Number;
    private String Available_Days;

     public Patient()
    {

    }

    public Patient(String name, String speciality, long phone_Number, String available_Days) {
        Name = name;
        Speciality = speciality;
        Phone_Number = phone_Number;
        Available_Days = available_Days;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return Name;
    }
    public void setName(String name) {
        this.Name = name;
    }
    public String getSpeciality() {
        return Speciality;
    }
    public void setSpeciality(String speciality) {
        this.Speciality = speciality;
    }
    public long getPhone_Number() {
        return Phone_Number;
    }
    public void setPhone_Number(long phone_Number) {
        this.Phone_Number = phone_Number;
    }
    public String getAvailable_Days() {
        return Available_Days;
    }
    public void setAvailable_Days(String available_Days) {
        this.Available_Days = available_Days;
    }

    @Override
    public String toString() {
        return "Patient [id=" + id + ", Name=" + Name + ", Speciality=" + Speciality + ", Phone_Number=" + Phone_Number
                + ", Available_Days=" + Available_Days + "]";
    }

   
   

    
}
