package org.tpn81954.imdb.controlador;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.tpn81954.imdb.servicio.MovieService;

@Controller
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }


    // GET /movies/buscar?texto=...   → templates/movies/buscar.html
    @GetMapping("/buscar")
    public String buscar(@RequestParam(defaultValue = "") String texto, Model model) {
        model.addAttribute("texto", texto);
        if (!texto.isBlank()) {
            model.addAttribute("movies", movieService.buscarPorNombre(texto));
        }
        return "movies/buscar";
    }

    @GetMapping("/{id}")

    public String ficha(@PathVariable Integer id, Model model) {

        model.addAttribute("movie", movieService.findById(id));
        return "movies/detail";
    }

    // GET /movies/ranking   → templates/movies/ranking.html
    @GetMapping("/ranking")
    public String ranking(Model model) {
        model.addAttribute("peliculas", movieService.ranking());
        return "movies/ranking";
    }
}
