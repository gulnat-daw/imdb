package org.tpn81954.imdb.repository;

import org.tpn81954.imdb.entity.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DirectorRepository extends JpaRepository<Director, Integer> {

    Optional<Director> findByLastNameContainingIgnoreCaseOrderByLastName(String text);

}
