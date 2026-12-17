package org.tpn81954.imdb.dto;

import java.util.List;

public record MovieDetalle(Integer id, String titulo, List<GenreResumen> genres) {

}
