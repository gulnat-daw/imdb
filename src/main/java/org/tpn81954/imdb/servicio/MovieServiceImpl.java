package org.tpn81954.imdb.servicio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tpn81954.imdb.dto.*;
import org.tpn81954.imdb.entity.*;
import org.tpn81954.imdb.repository.CommentRepository;
import org.tpn81954.imdb.repository.MovieRepository;
import org.tpn81954.imdb.repository.RoleRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MovieServiceImpl implements MovieService {

    private static final String USUARIO_BAJA = "Usuario dado de baja";

    private final MovieRepository movieRepository;
    private final RoleRepository roleRepository;
    private final CommentRepository commentRepository;

    public MovieServiceImpl(MovieRepository movieRepository,
                            RoleRepository roleRepository,
                            CommentRepository commentRepository) {
        this.movieRepository = movieRepository;
        this.roleRepository = roleRepository;
        this.commentRepository = commentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResumen> buscarPorNombre(String texto) {
        List<MovieResumen> resultado = new ArrayList<>();
        for (Movie movie : movieRepository.findByNameContainingIgnoreCaseOrderByName(texto.trim())) {
            resultado.add(new MovieResumen(movie.getId(), movie.getName(), movie.getRating()));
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

        List<DirectorResumen> directors = new ArrayList<>();
        for (Director director : movie.get().getDirectors()) {
            directors.add(new DirectorResumen(director.getId(),
                    director.getFirstName() + " " + director.getLastName()));
        }

        List<RoleResumen> reparto = new ArrayList<>();
        for (Role role : roleRepository.findByMovieIdOrderByActorLastNameAscActorFirstNameAsc(id)) {
            Actor actor = role.getActor();
            reparto.add(new RoleResumen(actor.getId(),
                    actor.getFirstName() + " " + actor.getLastName(),
                    role.getCharacterName()));
        }

        List<CommentResumen> comentarios = new ArrayList<>();
        for (Comment comment : commentRepository.findByMovieIdOrderByCreatedAtDesc(id)) {
            User author = comment.getAuthor();
            String autor = author.isActive() ? author.getUsername() : USUARIO_BAJA;
            comentarios.add(new CommentResumen(comment.getId(), autor, comment.getText(),
                    comment.getCreatedAt(), comment.getUpdatedAt() != null));
        }

        return new MovieDetalle(movie.get().getId(), movie.get().getName(),
                movie.get().getYear(), movie.get().getRating(),
                genres, directors, reparto, comentarios);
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

    @Override
    @Transactional(readOnly = true)
    public List<MoviePortada> portada() {
        List<MoviePortada> resultado = new ArrayList<>();
        for (Movie movie : movieRepository.findTop10ByRatingIsNotNullOrderByRatingDescNameAsc()) {
            resultado.add(new MoviePortada(movie.getId(), movie.getName(), movie.getYear(),
                    movie.getRating(), movie.getPosterUrl()));
        }
        return resultado;
    }
}