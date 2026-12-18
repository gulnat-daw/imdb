package org.tpn81954.imdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tpn81954.imdb.entity.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    boolean existsByAuthorIdAndMovieId(Long authorId, Integer movieId);

    long countByMovieId(Integer movieId);

    long deleteByMovieId(Integer movieId);

    List<Comment> findByMovieIdOrderByCreatedAtDesc(Integer movieId);

}
