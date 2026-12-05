package org.tpn81954.imdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.tpn81954.imdb.entity.MovieList;
import java.util.Optional;

public interface MovieListRepository extends JpaRepository<MovieList, Long> {

    Optional<MovieList> findByUserIdAndName(Long userId, String name);

    @Query("select count(m) from MovieList l join l.movies m where l.id = :listId")
    long countMovies(@Param("listId") Long listId);
}

