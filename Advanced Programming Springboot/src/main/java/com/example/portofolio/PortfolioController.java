package com.example.portofolio;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.portofolio.Project;

import java.util.ArrayList;
import java.util.List;

@Controller
public class PortfolioController {

    @GetMapping("/")
    public String showPortfolio(Model model) {
        // Membuat data dummy menggunakan Model class kita
        List<Project> myProjects = new ArrayList<>();
        myProjects.add(new Project("Infinity", "Divisi Event", 2025));
        myProjects.add(new Project("NPLC 13th", "Divisi Keamanan & Kesehatan", 2026));
        myProjects.add(new Project("O'Week 2026", "Inventory & Resource Department", 2026));

        // Memasukkan data ke dalam model untuk digunakan di Thymeleaf HTML
        model.addAttribute("developerName", "Jason Silvester Djaya");
        model.addAttribute("projects", myProjects);

        // Mengembalikan nama template HTML (index.html)
        return "index";
    }
}