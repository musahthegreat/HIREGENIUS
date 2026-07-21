package com.hiregenius.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hiregenius.model.Candidate;
public interface CandidateRepository extends JpaRepository<Candidate,Long>{}