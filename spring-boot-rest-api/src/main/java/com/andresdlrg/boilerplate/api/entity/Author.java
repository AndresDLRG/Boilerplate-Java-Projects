package com.andresdlrg.boilerplate.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "authors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Author extends BaseEntity {
    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 1000)
    private String biography;

    @Column(length = 255)
    private String photoUrl;
}
