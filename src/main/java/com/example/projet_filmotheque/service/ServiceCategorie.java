package com.example.projet_filmotheque.service;

import com.example.projet_filmotheque.entities.Categorie;
import com.example.projet_filmotheque.repository.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ServiceCategorie implements IServiceCategorie{

    @Autowired //Injecte des Repository dans les Services
    private CategorieRepository categorieRepository;

    @Override
    public Categorie createCategorie(Categorie categorie) {

        return categorieRepository.save(categorie);
    }

    @Override
    public Categorie findCategorieById(int id) {
        return categorieRepository.findById(id).get();
    }

    @Override
    public List<Categorie> findAllCategories() {
        return categorieRepository.findAll();
    }


    @Override
    public Categorie updateCategorie(Categorie C) {
        return null;
    }

    @Override
    public void deleteCategorie(int id) {

    }
    @Override
    public Boolean Categorieexiste(int id){
        return categorieRepository.existsById(id);

    }


}
