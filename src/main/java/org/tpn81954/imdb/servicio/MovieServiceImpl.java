package org.tpn81954.imdb.servicio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tpn81954.imdb.dto.GenreResumen;
import org.tpn81954.imdb.dto.MovieDetalle;
import org.tpn81954.imdb.dto.MovieResumen;
import org.tpn81954.imdb.entity.Genre;
import org.tpn81954.imdb.entity.Movie;
import org.tpn81954.imdb.repository.MovieRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResumen> buscarPorNombre(String texto) {
        List<MovieResumen> resultado = new ArrayList<>();
        for (Movie movie : movieRepository.findByNameContainingIgnoreCaseOrderByName(texto.trim())) {
            resultado.add(new MovieResumen(movie.getId(), movie.getName(),movie.getRating()));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public MovieDetalle findById(Integer id) {
        Optional<Movie> movie = movieRepository.findById(id);
        if (movie.isEmpty()) {
            throw new NoEncontradoException("No existe la película " + id);
        }
        List<GenreResumen> genres = new ArrayList<>();
        for (Genre genre : movie.get().getGenres()) {
            genres.add(new GenreResumen(genre.getId(), genre.getName()));
        }
        return new MovieDetalle(movie.get().getId(), movie.get().getName(), genres);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResumen> ranking() {
        return movieRepository.findTop10ByRatingIsNotNullOrderByRatingDescNameAsc()
                .stream()
                .map(this::toResumen)
                .toList();
    }

    private MovieResumen toResumen(Movie movie) {
        return new MovieResumen(movie.getId(), movie.getName(), movie.getRating());
    }

}