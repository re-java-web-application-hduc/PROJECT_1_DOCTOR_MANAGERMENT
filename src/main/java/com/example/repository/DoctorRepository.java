package com.example.repository;

import com.example.model.Doctor;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class DoctorRepository{

    private static List<Doctor> doctors = new ArrayList<>();

    public DoctorRepository() {
        doctors.add(new Doctor(1, "Nguyen Van A", "Cardiology", 10, "0123456789", "HCM", "doctor1.jpg"));
        doctors.add(new Doctor(2, "Tran Thi B", "Dermatology", 7, "0987654321", "Hanoi", "doctor2.jpg"));
        doctors.add(new Doctor(3, "Le Van C", "Neurology", 12, "0111222333", "Da Nang", "doctor3.jpg"));
        doctors.add(new Doctor(4, "Pham Thi D", "Pediatrics", 5, "0222333444", "Can Tho", "doctor4.jpg"));
        doctors.add(new Doctor(5, "Hoang Van E", "Orthopedics", 8, "0333444555", "Hue", "doctor5.jpg"));
    }

    public List<Doctor> findAll() {
        return doctors;
    }
}