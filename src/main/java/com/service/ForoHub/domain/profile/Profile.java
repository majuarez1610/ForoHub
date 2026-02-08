package com.service.ForoHub.domain.profile;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "profile")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Example values: ROLE_USER, ROLE_ADMIN
     */
    @Column(nullable = false, unique = true, length = 100)
    private String name;
}
