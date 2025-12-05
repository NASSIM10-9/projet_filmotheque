package com.example.projet_filmotheque.service;
import com.example.projet_filmotheque.entities.Categorie;

import com.example.projet_filmotheque.entities.Film;

import java.util.List;

public interface IServiceCategorie {

    public Categorie createCategorie(Categorie C);
    public Categorie findCategorieById(int id);
    public List<Categorie> findAllCategories();
    public Categorie updateCategorie(Categorie C);
    public void deleteCategorie(int id);

    Boolean Categorieexiste(int id);
}
