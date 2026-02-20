package com.example.spring_mvc_lab.controller;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String about(Model model){
        model.addAttribute("textHello", "Hello Thomas from about page");
        model.addAttribute("alamat", "Kalimantan, Indonesia");
        model.addAttribute("tempatTanggalLahir", "Muhi Riam");
        model.addAttribute("email", "2481011@unai.edu");
        model.addAttribute("noTelepon", "082159711420");
        model.addAttribute("pendidikan", "S1 Teknik Informatika");
        model.addAttribute("hobi", "GYM");
        return "about";
    }
}
