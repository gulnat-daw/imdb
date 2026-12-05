package org.tpn81954.imdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tpn81954.imdb.entity.Actor;
import java.util.Optional;

// Solo una interfaz: Spring crea la clase que la implementa al arrancar.
// JpaRepository<Actor, Integer> = "repositorio de Actor, cuyo id es un Integer"
public interface ActorRepository extends JpaRepository<Actor, Integer> {

    Optional<Actor> findByFirstNameAndLastName(String firstName, String lastName);
}

