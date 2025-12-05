package com.example.projet_filmotheque.service;

import com.example.projet_filmotheque.entities.Acteur;
import com.example.projet_filmotheque.repository.ActeurRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ServiceActeur implements IServiceActeur {

    private final ActeurRepository acteurRepository;

    @Override
    public Acteur writeActeur(Acteur acteur) {
        // Save or update the actor
        return acteurRepository.save(acteur);
    }

    @Override
    public Acteur findActeurById(int id) {
        // Return null if actor is not found, to align with TP8 behavior
        return acteurRepository.findById(id).orElse(null);
    }

    @Override
    public List<Acteur> findAllActeurs() {
        return acteurRepository.findAll();
    }

    @Override
    public void deleteActeurById(int id) {
        // Check if the actor exists before deletion to avoid exceptions
        if (acteurRepository.existsById(id)) {
            acteurRepository.deleteById(id);
        } else {
            throw new RuntimeException("Acteur with ID " + id + " not found");
        }
    }
}