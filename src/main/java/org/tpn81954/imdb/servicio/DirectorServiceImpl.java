package org.tpn81954.imdb.servicio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tpn81954.imdb.dto.DirectorFilmografia;
import org.tpn81954.imdb.dto.MovieYear;
import org.tpn81954.imdb.entity.Director;
import org.tpn81954.imdb.entity.Movie;
import org.tpn81954.imdb.repository.DirectorRepository;
import org.tpn81954.imdb.repository.MovieRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DirectorServiceImpl implements DirectorService{

    private final DirectorRepository directorRepository;
    private final MovieRepository movieRepository;

    public DirectorServiceImpl(DirectorRepository directorRepository,
                               MovieRepository movieRepository) {
        this.directorRepository = directorRepository;
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public DirectorFilmografia movies(Integer id) {
        Optional<Director> director = directorRepository.findById(id);
        if (director.isEmpty()) {
            throw new NoEncontradoException("No existe el director " + id);
        }

        List<MovieYear> movieYears = new ArrayList<>();
        for (Movie movie : movieRepository.findByDirectorsIdOrderByYearAscNameAsc(id)) {
            movieYears.add(new MovieYear(movie.getId(), movie.getName(), movie.getYear()));
        }

        String nombre = director.get().getFirstName() + " " + director.get().getLastName();
        return new DirectorFilmografia(director.get().getId(), nombre, movieYears);
    }
}
