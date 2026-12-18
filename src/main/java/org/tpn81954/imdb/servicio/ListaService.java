package org.tpn81954.imdb.servicio;

import org.tpn81954.imdb.dto.ListaDetalle;

public interface ListaService {

    ListaDetalle findById(Long id);
}
