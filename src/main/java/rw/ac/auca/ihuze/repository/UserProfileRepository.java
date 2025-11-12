package rw.ac.auca.ihuze.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.UserProfile;

import java.util.Optional;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    // Required: findBy... methods
    Optional<UserProfile> findByUserId(Long userId);

    // Required: existsBy... methods
    boolean existsByUserId(Long userId);
}