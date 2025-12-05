package com.example.projet_filmotheque.controller;

import com.example.projet_filmotheque.entities.Film;
import com.example.projet_filmotheque.service.IServiceCategorie;
import com.example.projet_filmotheque.service.IServiceFilm;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.util.List;

@RestController
@RequestMapping("/api/films")
@AllArgsConstructor
public class ResetFilmController {

    IServiceFilm iServiceFilm;
    IServiceCategorie iServiceCategorie;

    @GetMapping("")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of all films retrieved successfully")
    })
    public ResponseEntity<List<Film>> getAllFilms() {
        return new ResponseEntity<>(iServiceFilm.findAllFilms(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Film found"),
            @ApiResponse(responseCode = "404", description = "Film not found")
    })
    public ResponseEntity<?> find(@PathVariable int id) {
        if (!iServiceFilm.Filmexiste(id))
            return new ResponseEntity<>("Film not found", HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(iServiceFilm.findFilmById(id), HttpStatus.OK);
    }

    @PostMapping("/add")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Film successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid film data")
    })
    public ResponseEntity<Film> addFilm(@RequestBody Film film) {
        return new ResponseEntity<>(iServiceFilm.createFilm(film), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Film updated successfully"),
            @ApiResponse(responseCode = "404", description = "Film not found for update")
    })
    public ResponseEntity<?> updateFilm(@RequestBody Film film) {
        if (iServiceFilm.Filmexiste(film.getId()))
            return new ResponseEntity<>(iServiceFilm.updateFilm(film.getId(), film), HttpStatus.OK);
        else
            return new ResponseEntity<>("Film not found", HttpStatus.NOT_FOUND);
    }

    @GetMapping("/findByTitle")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Films retrieved by title successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid title parameter")
    })
    public ResponseEntity<List<Film>> getFilmsByTitle(@RequestParam String title) {
        return new ResponseEntity<>(iServiceFilm.findFilmByTitle(title), HttpStatus.OK);
    }

    @GetMapping("/cat/id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Films retrieved by category successfully"),
            @ApiResponse(responseCode = "404", description = "Category not found")
    })
    public ResponseEntity<?> getFilmsByCategorie(@RequestParam int idcat) {
        if (!iServiceCategorie.Categorieexiste(idcat) && idcat != 0) {
            return new ResponseEntity<>("Category not found", HttpStatus.NOT_FOUND);
        } else {
            if (idcat == 0)
                return new ResponseEntity<>(iServiceFilm.findAllFilms(), HttpStatus.OK);
            else
                return new ResponseEntity<>(iServiceFilm.findFilmsByCategorie(idcat), HttpStatus.OK);
        }
    }

    @DeleteMapping("/delete")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Film deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Film not found for deletion")
    })
    public ResponseEntity<String> deleteFilm(@RequestParam int id) {
        if (!iServiceFilm.Filmexiste(id))
            return new ResponseEntity<>("Film not found", HttpStatus.NOT_FOUND);
        else {
            iServiceFilm.deleteFilm(id);
            return new ResponseEntity<>("Film deleted", HttpStatus.OK);
        }
    }
}
