package com.example.projet_filmotheque.service;

import com.example.projet_filmotheque.entities.Film;
import org.springframework.http.HttpStatus;

import java.util.List;

public interface IServiceFilm {

    public Film createFilm(Film f);
    public Film findFilmById(int id);
    public List<Film> findAllFilms();
    public Film updateFilm(int id, Film f);
    public void deleteFilm(int id);
    public List<Film>findFilmByTitle(String title);
    public List<Film>findFilmsByCategorie(int idcat);
    Boolean Filmexiste(int id);

}