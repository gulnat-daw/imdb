package org.tpn81954.imdb.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles",
        uniqueConstraints = @UniqueConstraint(columnNames = {"actor_id", "movie_id", "role"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Role {

    @EmbeddedId
    private RoleId id;   // do NOT initialize it: Hibernate fills it from actor and movie

    @Column(name = "role", nullable = false)   // empty is allowed, null is not
    private String characterName;

    @MapsId("actorId")
    @ManyToOne(optional = false)
    @JoinColumn(name = "actor_id")
    private Actor actor;

    @MapsId("movieId")
    @ManyToOne(optional = false)
    @JoinColumn(name = "movie_id")
    private Movie movie;
}
