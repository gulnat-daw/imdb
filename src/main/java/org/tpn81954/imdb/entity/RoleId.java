package org.tpn81954.imdb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode   // a composite key class must implement equals and hashCode
public class RoleId implements Serializable {

    @Column(name = "actor_id")
    private Integer actorId;

    @Column(name = "movie_id")
    private Integer movieId;
}