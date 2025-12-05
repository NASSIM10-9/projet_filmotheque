package com.example.projet_filmotheque.repository;

import com.example.projet_filmotheque.entities.Acteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface ActeurRepository extends JpaRepository<Acteur, Integer> {

}
