package com.hiregenius.model;
import jakarta.persistence.*;
@Entity public class Candidate{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
private String fullName; private String email; private String skills; private int experience;
public Candidate(){} }