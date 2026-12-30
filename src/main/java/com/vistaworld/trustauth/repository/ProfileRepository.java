package com.vistaworld.trustauth.repository;

import com.vistaworld.trustauth.entity.Profile;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, UUID> {
    Optional<Profile> findByUsernameIgnoreCase(@NotBlank String username);

    Optional<Profile> findByAccountId(UUID id);
}
