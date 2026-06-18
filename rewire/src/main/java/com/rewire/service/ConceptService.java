package com.rewire.service;

import org.springframework.stereotype.Service;

@Service
public class ConceptService{
    private final ConceptRepository repository;

    public ConceptService(ConceptRepository repository){
        this.repository = repository;
    }
}