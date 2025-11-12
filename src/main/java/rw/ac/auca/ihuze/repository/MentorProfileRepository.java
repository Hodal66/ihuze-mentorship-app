package rw.ac.auca.ihuze.repository;

import rw.ac.auca.ihuze.model.entity.MentorProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MentorProfileRepository extends JpaRepository<MentorProfile, Long> {

    // All the methods used by the service
    List<MentorProfile> findByIsAvailableTrue();
    Page<MentorProfile> findByIsAvailableTrue(Pageable pageable);
    List<MentorProfile> findByIndustry(String industry);
    List<MentorProfile> findByExpertiseContaining(String expertise);
    List<MentorProfile> findBySkillsContaining(String skill);

    Optional<MentorProfile> findByUserId(Long userId);
    boolean existsByUserId(Long userId);
    List<MentorProfile> findByUser_Id(Long userId);

    Long countByIsAvailableTrue();
    Page<MentorProfile> findAllByOrderByUserFirstName(Pageable pageable);
}