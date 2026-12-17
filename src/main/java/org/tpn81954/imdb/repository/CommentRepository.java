package org.tpn81954.imdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tpn81954.imdb.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    boolean existsByAuthorIdAndMovieId(Long authorId, Integer movieId);

    long countByMovieId(Integer movieId);

    long deleteByMovieId(Integer movieId);
}
