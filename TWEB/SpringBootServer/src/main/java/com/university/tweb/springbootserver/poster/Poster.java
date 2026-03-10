package com.university.tweb.springbootserver.poster;

import com.university.tweb.springbootserver.movie.Movie;
import jakarta.persistence.*;

/**
 * Represents a poster entity stored in the database.
 * Contains the poster link associated with a movie.
 */
@Entity
public class Poster {

    /** Unique identifier of the poster (primary key). */
    @Id
    private Long id;

    /** Link to the poster image. */
    @Column(name = "link",columnDefinition = "TEXT")
    private String link;

    /** Represents the movie associated with this poster (foreign key). */
    @OneToOne( fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;
}
