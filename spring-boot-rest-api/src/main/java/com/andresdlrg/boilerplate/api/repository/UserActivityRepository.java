package com.andresdlrg.boilerplate.api.repository;

import com.andresdlrg.boilerplate.api.entity.UserActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface UserActivityRepository extends JpaRepository<UserActivity, UUID> {}
