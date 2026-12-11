package org.tpn81954.imdb.controlador;

package org.credencial.controlador;

import org.springframework.ui.Model;
import org.tpn81954.imdb.entity.Movie;
import org.tpn81954.imdb.entity.Actor;
import org.tpn81954.imdb.repository.MovieRepository;
import org.tpn81954.imdb.repository.ActorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Optional;

@Controller
@RequestMapping("/actors")
public class ActorController {

    private final ActorRepository actorRepository;
    private final MovieRepository movieRepository;

    public ActorController(ActorRepository actorRepository, MovieRepository movieRepository) {
        this.actorRepository = actorRepository;
        this.movieRepository = movieRepository;
    }

    // GET /artistas/{id}   Versión provisional: el controlador habla directamente con los repositorios
    @GetMapping("/{id}")

    public String ficha(@PathVariable Integer id, Model model) {

        model.addAttribute("actor", actorService.findById(id));
        return ("artista/ficha")


    }
}