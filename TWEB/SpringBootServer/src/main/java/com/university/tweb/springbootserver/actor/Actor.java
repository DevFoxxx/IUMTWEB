package com.university.tweb.springbootserver.actor;

import com.university.tweb.springbootserver.movie.Movie;
import jakarta.persistence.*;

@Entity
@Table(name = "actor")
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String role;

    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;

    // Default constructor
    public Actor() {}

    // Constructor with all fields
    public Actor(Long id, Long movieId, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    //Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
