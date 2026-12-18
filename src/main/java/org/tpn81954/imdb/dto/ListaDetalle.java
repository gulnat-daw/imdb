package org.tpn81954.imdb.dto;

import java.util.List;

public record ListaDetalle(Long id, String nombre, String descripcion,
                           String duenyo, List<MovieResumen> peliculas) {
}
