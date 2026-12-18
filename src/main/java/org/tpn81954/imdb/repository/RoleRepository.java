package org.tpn81954.imdb.repository;

import org.tpn81954.imdb.entity.Role;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Integer> {

    // Comprobación 2-r.actor.lastName
    @EntityGraph(attributePaths = {"actor", "movie"})
    List<Role> findByMovieIdOrderByActorLastNameAscActorFirstNameAsc(Integer movieId);

    @EntityGraph(attributePaths = "movie")
    List<Role> findByActorIdOrderByMovieYearAscMovieNameAsc(Integer actorId);

    // Comprobación 3-la filmografía empieza en Role: r.actor.firstName, r.movie.year
    @EntityGraph(attributePaths = {"actor", "movie"})
    List<Role> findByActorFirstNameAndActorLastNameOrderByMovieYear(String firstName, String lastName);

    long countByActorFirstNameAndActorLastName(String firstName, String lastName);

    long countByMovieId(Integer movieId);

    // Comprobación 10- borrado derivado (necesita transacción)
    long deleteByMovieId(Integer movieId);
}
