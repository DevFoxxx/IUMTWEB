package com.university.tweb.springbootserver.actor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActorService {

    @Autowired
    private ActorRepository actorRepository;

    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    public List<Actor> getActorsByMovieId(Long movieId) {
        return actorRepository.findByMovieId(movieId);
    }

    public List<Actor> getActorsByName(String name) {
        return actorRepository.findByNameIgnoreCase(name);
    }

    public List<Actor> getActorsByRole(String role) {
        return actorRepository.findByRoleIgnoreCase(role);
    }
}
