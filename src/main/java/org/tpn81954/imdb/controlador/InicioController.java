package org.tpn81954.imdb.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.tpn81954.imdb.servicio.MovieService;

@Controller
public class InicioController {

    private final MovieService movieService;

    // Atributo del controlador: hay UN solo objeto InicioController para toda la aplicación,
    // así que este contador lo comparten todas las personas que visitan la portada.
    private int visitas = 0;

    public InicioController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Sin @ResponseBody: el String que devuelve es el NOMBRE de la vista (templates/index.html)
    @GetMapping({"/", "/inicio"})
    public String portada(Model model) {
        visitas++;
        model.addAttribute("visitas", visitas);
        model.addAttribute("movies", movieService.portada());
        return "index";
    }


}