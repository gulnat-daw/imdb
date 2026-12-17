package org.tpn81954.imdb.servicio;

import org.tpn81954.imdb.dto.ActorResumen;
import org.tpn81954.imdb.dto.ActorDetalle;
import org.tpn81954.imdb.dto.MovieResumen;
import org.tpn81954.imdb.entity.Actor;
import org.tpn81954.imdb.entity.Movie;
import org.tpn81954.imdb.repository.ActorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tpn81954.imdb.repository.MovieRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
//@RequiredArgsConstructor
//@Transactional(readOnly = true)
public class ActorServiceImpl implements ActorService {

    private final ActorRepository actorRepository;
    private final MovieRepository movieRepository;

    public ActorServiceImpl(ActorRepository actorRepository, MovieRepository movieRepository) {
        this.actorRepository = actorRepository;
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActorResumen> buscarPorNombre(String texto) {
        List<ActorResumen> resultado = new ArrayList<>();
        for (Actor actor : actorRepository.buscarPorNombre(texto.trim())) {
            resultado.add(new ActorResumen(actor.getId(), nombreCompleto(actor)));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public ActorDetalle buscarPorId(Integer id) {
        Optional<Actor> actor = actorRepository.findById(id);
        if (actor.isEmpty()) {
            throw new NoEncontradoException("No existe el actor " + id);
        }
        List<MovieResumen> movies = new ArrayList<>();
        for (Movie movie : movieRepository.findByActorIdOrderByName(id)) {
            movies.add(new MovieResumen(movie.getId(), movie.getName(), movie.getRating()));
        }
        return new ActorDetalle(actor.get().getId(), nombreCompleto(actor.get()), movies);
    }

    // first_name y last_name admiten NULL en la BD: evita "Tom null"
    private String nombreCompleto(Actor actor) {
        String first = actor.getFirstName() == null ? "" : actor.getFirstName();
        String last = actor.getLastName() == null ? "" : actor.getLastName();
        return (first + " " + last).trim();
    }

}