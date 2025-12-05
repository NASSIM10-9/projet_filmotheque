package com.example.projet_filmotheque.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.projet_filmotheque.entities.Film;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Integer> {
    List<Film> findByTitreContaining(String Titre);
    List<Film> findAllByOrderByTitreAsc();
    List<Film> findByCategorieId(int idCategorie);
}

