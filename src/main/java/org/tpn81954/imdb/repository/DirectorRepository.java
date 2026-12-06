package org.tpn81954.imdb.repository;

import org.tpn81954.imdb.entity.Director;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DirectorRepository extends JpaRepository<Director, Integer> {

    Optional<Director> findByFirstNameAndLastName(String firstName, String lastName);

    List<Director> findByLastNameContainingIgnoreCaseOrderByLastName(String text);

}
