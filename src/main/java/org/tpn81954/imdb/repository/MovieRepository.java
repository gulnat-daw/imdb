package org.tpn81954.imdb.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.tpn81954.imdb.entity.Movie;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    // Comprobación 1: el EntityGraph carga géneros y directores junto con la película
    // (la consola no tiene transacción, así que no se pueden cargar después de forma LAZY)
    @EntityGraph(attributePaths = {"genres", "directors"})
    Optional<Movie> findWithGenresAndDirectorsById(Integer id);

    // Comprobación 4- m.directors.firstName
    List<Movie> findByDirectorsFirstNameAndDirectorsLastNameOrderByYear(String firstName, String lastName);

    // Comprobación 5
    List<Movie> findByGenresNameOrderByRatingDesc(String genreName);

    // Comprobación 6- Top10 limita; dos criterios de orden, cada uno con su sentido
    List<Movie> findTop10ByRatingIsNotNullOrderByRatingDescNameAsc();

    // Comprobación 7
    List<Movie> findByRatingIsNullOrderByName();

    // Comprobación 8: Containing = LIKE '%texto%', IgnoreCase = sin distinguir mayúsculas
    List<Movie> findByNameContainingIgnoreCaseOrderByName(String text);

    //CU-05
    List<Movie> findByDirectorsIdOrderByYearAscNameAsc(Integer directorId);

    @Query("""
    SELECT m FROM Role r JOIN r.movie m
    WHERE r.actor.id = :actorId
    ORDER BY m.name
    """)
    List<Movie> findByActorIdOrderByName(@Param("actorId") Integer actorId);

    @Query("""
        SELECT m FROM Movie m JOIN m.genres g
        WHERE g.id = :genreId
        ORDER BY m.name
        """)
    List<Movie> findByGenreIdOrderByName(@Param("genreId") Integer genreId);

    @Query("select m from MovieList l join l.movies m where l.id = :id order by m.name")
    List<Movie> findByListId(@Param("id") Long id);

}