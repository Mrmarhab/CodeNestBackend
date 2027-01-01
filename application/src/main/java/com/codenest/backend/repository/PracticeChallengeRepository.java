package com.codenest.backend.repository;

import com.codenest.backend.entity.PracticeChallenge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PracticeChallengeRepository extends JpaRepository<PracticeChallenge, String> {
    List<PracticeChallenge> findAllByOrderBySortOrderAsc();
}
