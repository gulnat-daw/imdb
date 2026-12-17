package org.tpn81954.imdb.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.tpn81954.imdb.servicio.MovieService;

@Controller
public class RankingController {

    private final MovieService movieService;

    public RankingController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/ranking")
    public String ranking(Model model) {
        model.addAttribute("movies", movieService.ranking());
        return "movies/ranking";
    }
}