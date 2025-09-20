package com.example.farmmate.Entities.GEvent;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class test {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

}
