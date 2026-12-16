package org.tpn81954.imdb.controlador;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.tpn81954.imdb.entity.Actor;
import org.tpn81954.imdb.repository.MovieRepository;
import org.tpn81954.imdb.repository.ActorRepository;
import org.springframework.stereotype.Controller;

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

    /* Busca del solo de apellido
    // GET /actors/buscar?texto=...   → templates/actors/buscar.html - solo busca de 1 parametro - apellido
    @GetMapping("/buscar")
    public String buscar(@RequestParam(defaultValue = "") String texto, Model model) {
        // El texto vuelve a la vista para que el formulario lo muestre otra vez
        model.addAttribute("texto", texto);
        return "actors/buscar";
    }

     */

    @GetMapping("/actors/buscar")
    public String buscarActores(@RequestParam(name = "texto", required = false) String texto, Model model) {
        // 1. Send 'texto' back so th:value="${texto}" keeps the input filled
        model.addAttribute("texto", texto);

        // 2. Search only if the user submitted a name
        if (texto != null && !texto.isBlank()) {
            String[] partes = texto.trim().split("\\s+", 2); // Split into [firstName, lastName]
            if (partes.length == 2) {
                Optional<Actor> actor = actorRepository.findByFirstNameAndLastName(partes[0], partes[1]);
                model.addAttribute("actor", actor.orElse(null));
            }
        }
        return "actors/buscar";
    }


    public String ficha(@PathVariable Integer id, Model model) {

        model.addAttribute("actor", actorService.findById(id));
        return ("actors/ficha");


    }
}