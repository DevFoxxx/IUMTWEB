package com.university.tweb.springbootserver.actor;

import com.university.tweb.springbootserver.DTOs.ActorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

//Repository interface for the Actor entity
@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {

    //Retrieves a list of actors that played in a specific movie
    List<Actor> findByMovieId(Long movieId);

    //Finds all actors who played a specific character
    List<Actor> findByRoleIgnoreCase(String role);

    //Finds all actors with a given name (useful for multiple actors with same name)
    List<Actor> findByNameIgnoreCase(String name);

    @Query("""
    SELECT new com.university.tweb.springbootserver.DTOs.ActorDTO(
        a.id, a.name, a.role
    )
    FROM Actor a
    WHERE a.movie.id = :movieId
""")
    List<ActorDTO> findAllByMovieId(@Param("movieId") Long movieId);
}


