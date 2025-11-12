package rw.ac.auca.ihuze.repository;

import rw.ac.auca.ihuze.model.entity.MenteeProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MenteeProfileRepository extends JpaRepository<MenteeProfile, Long> {
    Optional<MenteeProfile> findByUserId(Long userId);
    boolean existsByUserId(Long userId);
    List<MenteeProfile> findByUser_Id(Long userId);
}