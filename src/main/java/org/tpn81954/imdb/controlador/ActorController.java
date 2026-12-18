package org.tpn81954.imdb.controlador;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.tpn81954.imdb.servicio.ActorService;

@Controller
@RequestMapping("/actors")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    // PASO3. GET /artistas/buscar?texto=...   → templates/artistas/buscar.html
    @GetMapping("/buscar")
    public String buscarActores(@RequestParam(defaultValue = "") String texto, Model model) {
        // El texto vuelve a la vista para que el formulario lo muestre otra vez
        model.addAttribute("texto", texto);
        // Solo se busca si han escrito algo: si no, la vista no recibe "actores"
        if (!texto.isBlank()) {
            model.addAttribute("actores", actorService.buscarPorNombre(texto));
        }
        return "actors/buscar";
    }

    @GetMapping("/{id}")
    public String detalleActor(@PathVariable Integer id, Model model) {
        model.addAttribute("actor", actorService.buscarPorId(id));
        model.addAttribute("filmografia", actorService.filmografia(id));
        return "actors/detail";
    }

}
