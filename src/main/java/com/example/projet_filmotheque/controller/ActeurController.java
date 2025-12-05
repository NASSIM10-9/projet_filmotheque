package com.example.projet_filmotheque.controller;

import com.example.projet_filmotheque.entities.Acteur;
import com.example.projet_filmotheque.service.IServiceActeur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/acteurs")
public class ActeurController {

    @Autowired
    private IServiceActeur serviceActeur;

    // List all actors
    @GetMapping
    public String listActeurs(Model model) {
        model.addAttribute("acteurs", serviceActeur.findAllActeurs());
        return "acteurslist";
    }

    // Show form to add a new actor
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("acteur", new Acteur());
        return "ajoutacteur";
    }

    // Handle form submission to add a new actor
    @PostMapping("/add")
    public String addActeur(@ModelAttribute Acteur acteur) {
        serviceActeur.writeActeur(acteur);
        return "redirect:/acteurs";
    }

    // Show form to edit an existing actor
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Acteur acteur = serviceActeur.findActeurById(id);
        if (acteur == null) {
            return "redirect:/acteurs"; // Or show an error page
        }
        model.addAttribute("acteur", acteur);
        return "acteurupdate";
    }

    // Handle form submission to update an actor
    @PostMapping("/update")
    public String update(@ModelAttribute Acteur acteur) {
        serviceActeur.writeActeur(acteur);
        return "redirect:/acteurs";
    }

    // Delete an actor
    @GetMapping("/delete/{id}")
    public String deleteActeur(@PathVariable int id) {
        try {
            serviceActeur.deleteActeurById(id);
        } catch (RuntimeException e) {
            // Log the error or redirect to an error page if needed
        }
        return "redirect:/acteurs";
    }
}