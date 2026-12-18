package org.tpn81954.imdb.repository;

import org.tpn81954.imdb.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Integer> {

    // Comprobación 2
    List<Role> findByMovieIdOrderByActorLastNameAscActorFirstNameAsc(Integer movieId);

    List<Role> findByActorIdOrderByMovieYearAscMovieNameAsc(Integer actorId);

    // Comprobación 3
    List<Role> findByActorFirstNameAndActorLastNameOrderByMovieYear(String firstName, String lastName);

    long countByActorFirstNameAndActorLastName(String firstName, String lastName);

    long countByMovieId(Integer movieId);
}
