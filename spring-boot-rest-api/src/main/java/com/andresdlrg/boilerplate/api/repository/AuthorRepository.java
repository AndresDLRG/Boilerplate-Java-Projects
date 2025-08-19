package com.andresdlrg.boilerplate.api.repository;

import com.andresdlrg.boilerplate.api.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface AuthorRepository extends JpaRepository<Author, UUID> {}
