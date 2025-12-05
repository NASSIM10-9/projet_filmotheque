package com.example.projet_filmotheque.service;

import com.example.projet_filmotheque.entities.Acteur;

import java.util.List;

public interface IServiceActeur {
    public Acteur writeActeur(Acteur acteur);
    public Acteur findActeurById(int id);
    public List<Acteur> findAllActeurs();
    public void deleteActeurById(int id);
}
