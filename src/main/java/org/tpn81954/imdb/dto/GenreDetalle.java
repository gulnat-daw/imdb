package org.tpn81954.imdb.dto;

import java.util.List;

public record GenreDetalle(Integer id, String nombre, List<MovieResumen> movies) {

}