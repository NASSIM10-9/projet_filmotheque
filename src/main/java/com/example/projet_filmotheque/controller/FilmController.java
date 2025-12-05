package com.example.projet_filmotheque.controller;

import com.example.projet_filmotheque.entities.Acteur;
import com.example.projet_filmotheque.entities.Categorie;
import com.example.projet_filmotheque.entities.Film;
import com.example.projet_filmotheque.service.IServiceActeur;
import com.example.projet_filmotheque.service.IServiceCategorie;
import com.example.projet_filmotheque.service.IServiceFilm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/film/")
public class FilmController {

    private final IServiceFilm iServiceFilm;
    private final IServiceCategorie iServiceCategorie;
    private final IServiceActeur iServiceActeur;

    @Autowired
    public FilmController(IServiceFilm iServiceFilm, IServiceCategorie iServiceCategorie, IServiceActeur iServiceActeur) {
        this.iServiceFilm = iServiceFilm;
        this.iServiceCategorie = iServiceCategorie;
        this.iServiceActeur = iServiceActeur;
    }

    // Display all films with search and category filter options
    @GetMapping("all")
    public String all(Model model) {
        model.addAttribute("films", iServiceFilm.findAllFilms());
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
        model.addAttribute("mot", "");
        model.addAttribute("idcat", 0);
        return "affiche";
    }

    // Handle search by title
    @PostMapping("find")
    public String find(@RequestParam("title") String titre, Model model) {
        model.addAttribute("films", iServiceFilm.findFilmByTitle(titre));
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
        model.addAttribute("mot", titre);
        model.addAttribute("idcat", 0);
        return "affiche";
    }

    // Handle category filter
    @PostMapping("filterByCategorie")
    public String filterByCategorie(@RequestParam("idcat") int idcat, Model model) {
        List<Film> films = idcat == 0 ? iServiceFilm.findAllFilms() : iServiceFilm.findFilmsByCategorie(idcat);
        model.addAttribute("films", films);
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
        model.addAttribute("mot", "");
        model.addAttribute("idcat", idcat);
        return "affiche";
    }

    // Show the form to add a new film
    @GetMapping("new")
    public String afficheNewForm(Model model) {
        model.addAttribute("film", new Film());
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
        return "ajout";
    }

    // Handle submission of the add film form
    @PostMapping("add")
    public String add(@ModelAttribute Film film, @RequestParam(value = "acteurs", required = false) List<Integer> acteurIds, Model model) {
        try {
            if (film.getTitre() == null || film.getTitre().trim().isEmpty()) {
                model.addAttribute("error", "Le titre est requis.");
                model.addAttribute("categories", iServiceCategorie.findAllCategories());
                model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
                return "ajout";
            }
            if (acteurIds != null) {
                List<Acteur> acteurs = acteurIds.stream()
                        .map(id -> iServiceActeur.findActeurById(id))
                        .filter(acteur -> acteur != null)
                        .collect(Collectors.toList());
                film.setActeurs(acteurs);
            } else {
                film.setActeurs(List.of());
            }
            iServiceFilm.createFilm(film);
            return "redirect:/film/all";
        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de l'ajout du film : " + e.getMessage());
            model.addAttribute("categories", iServiceCategorie.findAllCategories());
            model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
            return "ajout";
        }
    }

    // Show the form to edit an existing film
    @GetMapping("update/{id}")
    public String showUpdateForm(@PathVariable("id") int id, Model model) {
        Film film = iServiceFilm.findFilmById(id);
        if (film == null) {
            model.addAttribute("error", "Film non trouvé.");
            return "error";
        }
        model.addAttribute("film", film);
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
        return "update";
    }

    // Handle submission of the edit film form
    @PostMapping("update/{id}")
    public String updateFilm(@PathVariable("id") int id, @ModelAttribute Film film, @RequestParam(value = "acteurs", required = false) List<Integer> acteurIds, Model model) {
        try {
            if (film.getTitre() == null || film.getTitre().trim().isEmpty()) {
                model.addAttribute("error", "Le titre est requis.");
                model.addAttribute("categories", iServiceCategorie.findAllCategories());
                model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
                return "update";
            }
            if (acteurIds != null) {
                List<Acteur> acteurs = acteurIds.stream()
                        .map(i -> iServiceActeur.findActeurById(i))
                        .filter(acteur -> acteur != null)
                        .collect(Collectors.toList());
                film.setActeurs(acteurs);
            } else {
                film.setActeurs(List.of());
            }
            iServiceFilm.updateFilm(id, film);
            return "redirect:/film/all";
        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de la modification du film : " + e.getMessage());
            model.addAttribute("categories", iServiceCategorie.findAllCategories());
            model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
            return "update";
        }
    }

    // Delete a film
    @GetMapping("delete/{id}")
    public String delete(@PathVariable("id") int id, Model model) {
        try {
            iServiceFilm.deleteFilm(id);
            return "redirect:/film/all";
        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de la suppression du film : " + e.getMessage());
            return "error";
        }
    }
}