package org.tpn81954.imdb.servicio;

import org.tpn81954.imdb.dto.GenreDetalle;
import org.tpn81954.imdb.dto.GenreLista;
import org.tpn81954.imdb.dto.GenreResumen;

import java.util.List;

public interface GenreService {

    List<GenreResumen> buscarPorNombre(String texto);

    GenreDetalle buscarPorId(Integer i);

    List<GenreLista> listar();
}