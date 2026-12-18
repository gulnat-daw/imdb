package org.tpn81954.imdb.dto;

import java.time.LocalDateTime;

public record CommentResumen(Long id, String autor, String texto,
                             LocalDateTime createdAt, boolean editado) {
}
