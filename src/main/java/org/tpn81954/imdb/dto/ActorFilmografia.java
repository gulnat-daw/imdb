package org.tpn81954.imdb.dto;

import java.util.List;

public record ActorFilmografia(Integer id, String nombre, List<PapelResumen> papeles) {
}
