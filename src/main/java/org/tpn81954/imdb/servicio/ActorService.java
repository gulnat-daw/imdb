package org.tpn81954.imdb.servicio;

import org.tpn81954.imdb.dto.ActorDetalle;
import org.tpn81954.imdb.dto.ActorFilmografia;
import org.tpn81954.imdb.dto.ActorResumen;

import java.util.List;


public interface ActorService {

    List<ActorResumen> buscarPorNombre(String texto);

    ActorDetalle buscarPorId(Integer id);

    ActorFilmografia filmografia(Integer id);

}