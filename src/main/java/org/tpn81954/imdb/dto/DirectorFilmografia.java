package org.tpn81954.imdb.dto;

import java.util.List;

public record DirectorFilmografia(Integer id, String nombre, List<MovieYear> movieYears) {
}
