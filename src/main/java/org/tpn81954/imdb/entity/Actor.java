package org.tpn81954.imdb.entity;

import jakarta.persistence.*;
import lombok.*;
import org.tpn81954.imdb.enumerated.Gender;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "actors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(length = 1)
    private Gender gender;

    @OneToMany(mappedBy = "actor")
    @ToString.Exclude
    private Set<Role> roles = new HashSet<>();
}
