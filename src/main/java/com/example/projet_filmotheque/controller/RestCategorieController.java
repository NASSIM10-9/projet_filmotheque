package com.example.projet_filmotheque.controller;

import com.example.projet_filmotheque.entities.Categorie;
import com.example.projet_filmotheque.service.IServiceCategorie;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.util.List;

@RestController
@RequestMapping("/api/Categories")
@AllArgsConstructor
public class RestCategorieController {

    IServiceCategorie serviceCategorie;

    @PostMapping("/add")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Category successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<Categorie> add(@RequestBody Categorie categorie) {
        return new ResponseEntity<>(serviceCategorie.createCategorie(categorie), HttpStatus.OK);
    }

    @GetMapping("/FindById")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Category found"),
            @ApiResponse(responseCode = "404", description = "Category not found")
    })
    public ResponseEntity<?> findById(@RequestParam int id) {
        if (!serviceCategorie.Categorieexiste(id))
            return new ResponseEntity<>("Category Not FOUND", HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(serviceCategorie.findCategorieById(id), HttpStatus.OK);
    }

    @GetMapping("/getall")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of all categories retrieved successfully")
    })
    public ResponseEntity<List<Categorie>> findAll() {
        return new ResponseEntity<>(serviceCategorie.findAllCategories(), HttpStatus.OK);
    }

    @PutMapping("/updatecat")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Category updated successfully"),
            @ApiResponse(responseCode = "404", description = "Category not found for update")
    })
    public ResponseEntity<?> update(@RequestBody Categorie categorie) {
        if (!serviceCategorie.Categorieexiste(categorie.getId()))
            return new ResponseEntity<>("Category Not Found", HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(serviceCategorie.updateCategorie(categorie), HttpStatus.OK);
    }

    @DeleteMapping("/deletcat")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Category deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Category not found for deletion")
    })
    public ResponseEntity<String> delete(@RequestParam int id) {
        if (!serviceCategorie.Categorieexiste(id))
            return new ResponseEntity<>("Category Not Found", HttpStatus.NOT_FOUND);
        else
            serviceCategorie.deleteCategorie(id);
        return new ResponseEntity<>("Category deleted", HttpStatus.OK);
    }
}
