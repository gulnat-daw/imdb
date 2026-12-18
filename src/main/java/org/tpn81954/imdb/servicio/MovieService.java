package org.tpn81954.imdb.servicio;

import org.tpn81954.imdb.dto.MovieDetalle;
import org.tpn81954.imdb.dto.MoviePortada;
import org.tpn81954.imdb.dto.MovieResumen;

import java.util.List;

public interface MovieService {

    List<MovieResumen> buscarPorNombre(String texto);

    MovieDetalle findById(Integer id);

    List<MovieResumen> ranking();

    List<MoviePortada> portada();
}