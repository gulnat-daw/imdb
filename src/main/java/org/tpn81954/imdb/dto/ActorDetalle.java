package org.tpn81954.imdb.dto;

import java.util.List;

public record ActorDetalle (Integer id, String nombre, List<MovieResumen> movies) {
}
