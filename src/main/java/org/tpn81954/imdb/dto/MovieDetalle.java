package org.tpn81954.imdb.dto;

import java.util.List;

public record MovieDetalle(Integer id, String titulo, Integer anyo, Float rating,
                           List<GenreResumen> genres,
                           List<DirectorResumen> directors,
                           List<RoleResumen> reparto,
                           List<CommentResumen> comentarios) {
}
