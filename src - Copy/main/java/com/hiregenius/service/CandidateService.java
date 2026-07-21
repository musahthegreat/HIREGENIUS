package com.hiregenius.service;
import java.util.*;import org.springframework.stereotype.Service;
import com.hiregenius.repository.*;import com.hiregenius.model.*;
@Service public class CandidateService{
private final CandidateRepository repo;
public CandidateService(CandidateRepository r){repo=r;}
public List<Candidate> all(){return repo.findAll();}
public Candidate save(Candidate c){return repo.save(c);}
}