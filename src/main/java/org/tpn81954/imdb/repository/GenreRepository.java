package org.tpn81954.imdb.repository;

import org.springframework.data.jpa.repository.Query;
import org.tpn81954.imdb.dto.GenreLista;
import org.tpn81954.imdb.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GenreRepository extends JpaRepository<Genre, Integer> {

    Optional<Genre> findByName(String name);

    List<Genre> findByNameContainingIgnoreCaseOrderByName(String texto);

    @Query("""
    SELECT new org.tpn81954.imdb.dto.GenreLista(g.id, g.name, COUNT(m))
    FROM Genre g LEFT JOIN g.movies m
    GROUP BY g.id, g.name
    ORDER BY g.name
    """)
    List<GenreLista> listarConNumeroMovies();

}