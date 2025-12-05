package com.example.projet_filmotheque.controller;

import com.example.projet_filmotheque.entities.Acteur;
import com.example.projet_filmotheque.service.IServiceActeur;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.util.List;

@RestController
@RequestMapping("/api/acteurs")
@AllArgsConstructor
public class RestActeurController {

    private IServiceActeur iServiceActeur;

    // Get all actors
    @GetMapping("")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of all actors retrieved successfully")
    })
    public ResponseEntity<List<Acteur>> getAllActeurs() {
        return new ResponseEntity<>(iServiceActeur.findAllActeurs(), HttpStatus.OK);
    }

    // Get an actor by ID
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Actor found"),
            @ApiResponse(responseCode = "404", description = "Actor not found")
    })
    public ResponseEntity<?> find(@PathVariable int id) {
        Acteur acteur = iServiceActeur.findActeurById(id);
        if (acteur == null) {
            return new ResponseEntity<>("Actor not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(acteur, HttpStatus.OK);
    }

    // Add a new actor
    @PostMapping("/add")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Actor successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid actor data")
    })
    public ResponseEntity<?> addActeur(@RequestBody Acteur acteur) {
        if (acteur.getNom() == null || acteur.getNom().trim().isEmpty() ||
                acteur.getPrenom() == null || acteur.getPrenom().trim().isEmpty()) {
            return new ResponseEntity<>("Nom and prenom are required", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(iServiceActeur.writeActeur(acteur), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Actor updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid actor data"),
            @ApiResponse(responseCode = "404", description = "Actor not found for update")
    })
    public ResponseEntity<?> updateActeur(@RequestBody Acteur acteur) {
        if (acteur.getId() == 0) {
            return new ResponseEntity<>("Actor ID is required for update", HttpStatus.BAD_REQUEST);
        }
        if (acteur.getNom() == null || acteur.getNom().trim().isEmpty() ||
                acteur.getPrenom() == null || acteur.getPrenom().trim().isEmpty()) {
            return new ResponseEntity<>("Nom and prenom are required", HttpStatus.BAD_REQUEST);
        }
        Acteur existingActeur = iServiceActeur.findActeurById(acteur.getId());
        if (existingActeur == null) {
            return new ResponseEntity<>("Actor not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(iServiceActeur.writeActeur(acteur), HttpStatus.OK);
    }

    // Delete an actor by ID
    @DeleteMapping("/delete")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Actor deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Actor not found for deletion")
    })
    public ResponseEntity<String> deleteActeur(@RequestParam int id) {
        Acteur acteur = iServiceActeur.findActeurById(id);
        if (acteur == null) {
            return new ResponseEntity<>("Actor not found", HttpStatus.NOT_FOUND);
        }
        iServiceActeur.deleteActeurById(id);
        return new ResponseEntity<>("Actor deleted", HttpStatus.OK);
    }
}