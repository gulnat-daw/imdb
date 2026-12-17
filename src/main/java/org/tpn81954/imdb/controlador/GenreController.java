package org.tpn81954.imdb.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.tpn81954.imdb.servicio.GenreService;

@Controller
@RequestMapping("/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    // GET /genres/buscar?texto=...
    @GetMapping("/buscar")
    public String buscarGeneros(@RequestParam(defaultValue = "") String texto, Model model) {
        model.addAttribute("texto", texto);
        if (!texto.isBlank()) {
            model.addAttribute("generos", genreService.buscarPorNombre(texto));
        }
        return "genres/buscar";
    }

    // GET /genres/{id}
    @GetMapping("/{id}")
    public String detalleGenero(@PathVariable Integer id, Model model) {
        model.addAttribute("genero", genreService.buscarPorId(id));
        return "genres/detalle";
    }

    // GET /generos   → templates/generos/lista.html
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("generos", genreService.listar());
        return "genres/lista";
    }
}