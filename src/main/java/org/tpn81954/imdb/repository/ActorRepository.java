package org.tpn81954.imdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.tpn81954.imdb.entity.Actor;

import java.util.List;
import java.util.Optional;

// Solo una interfaz: Spring crea la clase que la implementa al arrancar.
// JpaRepository<Actor, Integer> = "repositorio de Actor, cuyo id es un Integer"
public interface ActorRepository extends JpaRepository<Actor, Integer> {

    Optional<Actor> findByFirstNameAndLastName(String firstName, String lastName);

    //Entrega 2
    @Query("""
        SELECT a FROM Actor a
        WHERE LOWER(CONCAT(COALESCE(a.firstName, ''), ' ', COALESCE(a.lastName, '')))
              LIKE LOWER(CONCAT('%', :texto, '%'))
        ORDER BY a.lastName, a.firstName
        """)
    List<Actor> buscarPorNombre(@Param("texto") String texto);
}

