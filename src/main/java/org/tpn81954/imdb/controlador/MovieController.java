package org.tpn81954.imdb.controlador;

import org.springframework.ui.Model;
import org.tpn81954.imdb.repository.GenreRepository;
import org.tpn81954.imdb.repository.MovieRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/actors")
public class MovieController {

    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository, GenreRepository genreRepository) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
    }

    // GET /artistas/{id}   Versión provisional: el controlador habla directamente con los repositorios
    @GetMapping("/{id}")

    public String ficha(@PathVariable Integer id, Model model) {

        model.addAttribute("movie", movieService.findById(id));
        return ("movies/ficha");
    }

}
