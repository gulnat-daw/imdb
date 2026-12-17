package org.tpn81954.imdb.controlador;

import org.tpn81954.imdb.servicio.NoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Traduce las excepciones que dejan escapar los controladores a una respuesta con su código de estado
 * y su página de error. Vale para todos los controladores.
 */
@ControllerAdvice
public class ManejadorErrores {

    // El servicio no encontró lo que se pedía: 404 Not Found con la vista templates/error/404.html
    @ExceptionHandler(NoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String noEncontrado(NoEncontradoException ex, Model model) {
        model.addAttribute("mensaje", ex.getMessage());
        return "error/404";
    }

    // Un dato de la URL no tiene el tipo esperado (por ejemplo, /artistas/abc): 400 Bad Request
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String datoIncorrecto(MethodArgumentTypeMismatchException ex, Model model) {
        model.addAttribute("mensaje", "El valor «" + ex.getValue() + "» no es válido para " + ex.getName() + ".");
        return "error/400";
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String errorInterno(Exception ex, Model model) {
        model.addAttribute("mensaje", "Ha ocurrido un error inesperado en el servidor.");
        return "error/500";
    }
}
