package com.example.projet_filmotheque.service;

import com.example.projet_filmotheque.entities.Film;
import com.example.projet_filmotheque.repository.FilmRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceFilm implements IServiceFilm{
    @Autowired
    private FilmRepository filmRepository;
    @Override
    public Film createFilm(Film film) {
        return filmRepository.save(film);    }

    @Override
    public Film findFilmById(int id) {
        return filmRepository.findById(id).get();    }

    @Override
    public List<Film> findAllFilms() {
        List<Film> films = filmRepository.findAllByOrderByTitreAsc();
        return films;
    }

    @Override
    public Film updateFilm(int id, Film film) {
        return filmRepository.save(film);
    }
    @Override
    public void deleteFilm(int id) {
        filmRepository.deleteById(id);
    }

    @Override
    public List<Film> findFilmByTitle(String title) {
        return filmRepository.findByTitreContaining(title);
    }
    @Override
    public List<Film> findFilmsByCategorie(int idcat) {
        return filmRepository.findByCategorieId((idcat));
    }
    @Override
    public Boolean Filmexiste(int id){
        return filmRepository.existsById(id);
    }








}
















