package org.tpn81954.imdb.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.tpn81954.imdb.servicio.ListaService;

@Controller
@RequestMapping("/lists")
public class ListaController {

    private final ListaService listaService;

    public ListaController(ListaService listaService) {
        this.listaService = listaService;
    }

    // GET /lists/{id}   → templates/lists/detail.html
    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("lista", listaService.findById(id));
        return "lists/detail";
    }
}
