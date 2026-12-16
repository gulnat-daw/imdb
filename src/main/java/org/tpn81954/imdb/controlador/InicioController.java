package org.tpn81954.imdb.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    // Atributo del controlador: hay UN solo objeto InicioController para toda la aplicación,
    // así que este contador lo comparten todas las personas que visitan la portada.
    private int visitas = 0;

    // Sin @ResponseBody: el String que devuelve es el NOMBRE de la vista (templates/inicio.html)
    @GetMapping({"/", "/inicio"})
    public String portada(Model model) {
        visitas++;
        model.addAttribute("visitas", visitas);
        return "inicio";
    }
}