package com.andresdlrg.boilerplate.api.repository;

import com.andresdlrg.boilerplate.api.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface GenreRepository extends JpaRepository<Genre, UUID> {}
