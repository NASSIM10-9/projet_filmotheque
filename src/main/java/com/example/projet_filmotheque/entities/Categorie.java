package com.example.projet_filmotheque.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Categorie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //générer automatiquement la valeur de la clé primaire,
                                                        // généralement via une colonne auto-incrémentée.
    private int id;
    private String nom;

    @OneToMany(mappedBy = "categorie")
    @JsonIgnore
    List<Film> films;
}