package org.tpn81954.imdb.controlador;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.tpn81954.imdb.entity.Actor;
import org.tpn81954.imdb.repository.MovieRepository;
import org.tpn81954.imdb.repository.ActorRepository;
import org.springframework.stereotype.Controller;
import org.tpn81954.imdb.servicio.ActorService;

import java.util.Optional;

@Controller
@RequestMapping("/actors")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }
    /*Old de pr
    private final ActorRepository actorRepository;
    private final MovieRepository movieRepository;

    public ActorController(ActorRepository actorRepository, MovieRepository movieRepository) {
        this.actorRepository = actorRepository;
        this.movieRepository = movieRepository;
    }*/

    // GET /actor/{id}   Versión provisional: el controlador habla directamente con los repositorios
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

    // PASO3. GET /artistas/buscar?texto=...   → templates/artistas/buscar.html
    @GetMapping("/actors/buscar")
    public String buscarActores(@RequestParam(defaultValue = "") String texto, Model model) {
        // El texto vuelve a la vista para que el formulario lo muestre otra vez
        model.addAttribute("texto", texto);
        // Solo se busca si han escrito algo: si no, la vista no recibe "actores"
        if (!texto.isBlank()) {
            model.addAttribute("actores", actorService.buscarPorNombre(texto));
        }
        return "actors/buscar";
    }

    @GetMapping("/actors/{id}")
    public String detalleActor(@PathVariable Integer id, Model model) {
        model.addAttribute("actor", actorService.buscarPorId(id));
        return "actors/detalle";
    }


    /*Alternative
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
     */


    public String ficha(@PathVariable Integer id, Model model) {

        model.addAttribute("actor", actorService.findById(id));
        return ("actors/ficha");


    }
}
/* i had it in the class
@Controller
@RequestMapping("/artistas")
public class ArtistaControlador {
    private final ArtistaService artistaService;
    private final AlbumService albumService;

    public ArtistaController (ArtistaService )

 */

/*
 private final ArtistaService artistaService;

    // Inyección por constructor: Spring pasa aquí el servicio (paso 4)
    public ArtistaController(ArtistaService artistaService) {
        this.artistaService = artistaService;
    }

    // GET /artistas   Sin @ResponseBody: "redirect:" hace que el navegador pida otra ruta (302)
    @GetMapping
    public String inicio() {
        return "redirect:/artistas/buscar";
    }

    // GET /artistas/buscar?texto=...   (el formulario envía el texto en la consulta de la URL)
    @GetMapping("/buscar")
    @ResponseBody
    public String buscar(@RequestParam(defaultValue = "") String texto) {
        StringBuilder html = new StringBuilder();
        html.append("<h1>Buscar artistas</h1>");
        html.append("<form action=\"/artistas/buscar\" method=\"get\">")
                .append("<input name=\"texto\" value=\"").append(Html.esc(texto)).append("\">")
                .append(" <button>Buscar</button></form>");
        if (!texto.isBlank()) {
            List<ArtistaResumen> artistas = artistaService.buscarPorNombre(texto);
            html.append("<p>Artistas que contienen «").append(Html.esc(texto)).append("»: ")
                    .append(artistas.size()).append("</p><ul>");
            for (ArtistaResumen artista : artistas) {
                html.append("<li><a href=\"/artistas/").append(artista.id()).append("\">")
                        .append(Html.esc(artista.nombre())).append("</a></li>");
            }
            html.append("</ul>");
        }
        return html.toString();
    }

    // GET /artistas/{id}
    @GetMapping("/{id}")
    @ResponseBody
    public String ficha(@PathVariable Integer id) {
        ArtistaDetalle artista = artistaService.buscarPorId(id);
        StringBuilder html = new StringBuilder();
        html.append("<h1>").append(Html.esc(artista.nombre())).append("</h1>");
        if (artista.albumes().isEmpty()) {
            html.append("<p>Este artista no tiene álbumes en la tienda.</p>");
        } else {
            html.append("<p>").append(artista.albumes().size()).append(" álbumes:</p><ul>");
            for (AlbumResumen album : artista.albumes()) {
                html.append("<li><a href=\"/albumes/").append(album.id()).append("\">")
                        .append(Html.esc(album.titulo())).append("</a></li>");
            }
            html.append("</ul>");
        }
        return html.toString();
    }
}
 */