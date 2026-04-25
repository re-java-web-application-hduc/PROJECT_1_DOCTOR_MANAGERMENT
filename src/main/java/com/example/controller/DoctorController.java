package com.example.controller;

import com.example.service.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DoctorController{

    private final DoctorService service;

    public DoctorController(DoctorService service){
        this.service = service;
    }
    @GetMapping("/test")
    @ResponseBody
    public String test(){
        return "OK";
    }
    @GetMapping("/")
    public String home(){
        return "redirect:/doctors";
    }
    @GetMapping("/doctors")
    public String listDoctors(Model model){
        model.addAttribute("doctors", service.getAllDoctors());
        return "doctors/list";
    }
}