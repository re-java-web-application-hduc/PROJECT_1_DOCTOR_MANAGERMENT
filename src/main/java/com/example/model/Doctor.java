package com.example.model;

public class Doctor{
    private int id;
    private String doctorName;
    private String specialty;
    private int yearsOfExperience;
    private String phone;
    private String address;
    private String avatar;

    public Doctor(){}

    public Doctor(int id, String doctorName, String specialty,
                  int yearsOfExperience, String phone,
                  String address, String avatar){
        this.id = id;
        this.doctorName = doctorName;
        this.specialty = specialty;
        this.yearsOfExperience = yearsOfExperience;
        this.phone = phone;
        this.address = address;
        this.avatar = avatar;
    }

    // Getter Setter
    public int getId(){return id;}
    public void setId(int id) {this.id = id;}

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    public int getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(int yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
}