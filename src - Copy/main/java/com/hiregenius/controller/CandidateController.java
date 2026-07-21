package com.hiregenius.controller;
import org.springframework.web.bind.annotation.*;import java.util.*;
import com.hiregenius.model.*;import com.hiregenius.service.*;
@RestController @RequestMapping("/api/candidates")
public class CandidateController{
private final CandidateService s;
public CandidateController(CandidateService s){this.s=s;}
@GetMapping public List<Candidate> all(){return s.all();}
@PostMapping public Candidate save(@RequestBody Candidate c){return s.save(c);}
}