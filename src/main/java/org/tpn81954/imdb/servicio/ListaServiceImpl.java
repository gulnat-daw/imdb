package org.tpn81954.imdb.servicio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tpn81954.imdb.dto.ListaDetalle;
import org.tpn81954.imdb.dto.MovieResumen;
import org.tpn81954.imdb.entity.Movie;
import org.tpn81954.imdb.entity.MovieList;
import org.tpn81954.imdb.repository.MovieListRepository;
import org.tpn81954.imdb.repository.MovieRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ListaServiceImpl implements ListaService {

    private final MovieListRepository listRepository;
    private final MovieRepository movieRepository;

    public ListaServiceImpl(MovieListRepository listRepository,
                            MovieRepository movieRepository) {
        this.listRepository = listRepository;
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public ListaDetalle findById(Long id) {
        Optional<MovieList> lista = listRepository.findById(id);
        if (lista.isEmpty()) {
            throw new NoEncontradoException("No existe la lista " + id);
        }

        List<MovieResumen> peliculas = new ArrayList<>();
        for (Movie movie : movieRepository.findByListId(id)) {
            peliculas.add(new MovieResumen(movie.getId(), movie.getName(), movie.getRating()));
        }

        return new ListaDetalle(lista.get().getId(), lista.get().getName(),
                lista.get().getDescription(),
                lista.get().getOwner().getUsername(), peliculas);
    }
}
