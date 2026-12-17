package org.tpn81954.imdb.servicio;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tpn81954.imdb.dto.GenreDetalle;
import org.tpn81954.imdb.dto.GenreLista;
import org.tpn81954.imdb.dto.GenreResumen;
import org.tpn81954.imdb.dto.MovieResumen;
import org.tpn81954.imdb.entity.Genre;
import org.tpn81954.imdb.entity.Movie;
import org.tpn81954.imdb.repository.GenreRepository;
import org.tpn81954.imdb.repository.MovieRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;

    public GenreServiceImpl(GenreRepository genreRepository, MovieRepository movieRepository) {
        this.genreRepository = genreRepository;
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<GenreResumen> buscarPorNombre(String texto) {
        List<GenreResumen> resultado = new ArrayList<>();
        for (Genre genre : genreRepository.findByNameContainingIgnoreCaseOrderByName(texto.trim())) {
            resultado.add(new GenreResumen(genre.getId(), genre.getName()));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public GenreDetalle buscarPorId(Integer id) {
        Optional<Genre> genre = genreRepository.findById(id);
        if (genre.isEmpty()) {
            throw new NoEncontradoException("No existe el género " + id);
        }
        List<MovieResumen> movies = new ArrayList<>();
        for (Movie movie : movieRepository.findByGenreIdOrderByName(id)) {
            movies.add(new MovieResumen(movie.getId(), movie.getName(), movie.getRating()));
        }
        return new GenreDetalle(genre.get().getId(), genre.get().getName(), movies);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GenreLista> listar() {
        return genreRepository.listarConNumeroMovies();
    }

    /*desde entrega 1 error
    @Override
    @Transactional(readOnly = true)
    public List<GenreLista> listar() {
        List<GenreLista> resultado = new ArrayList<>();
        for (Genre genre : genreRepository.findAll(Sort.by("name"))) {
            resultado.add(new GenreLista(genre.getId(), genre.getName()));
        }
        return resultado;
    }*/

}