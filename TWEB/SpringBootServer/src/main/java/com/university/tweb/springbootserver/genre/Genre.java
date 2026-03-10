package com.university.tweb.springbootserver.genre;

import com.university.tweb.springbootserver.movie.Movie;
import jakarta.persistence.*;

@Entity
@Table(name = "genre")
public class Genre {
    @Id
    private Long id;
    private String genre;

    @OneToOne( fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;
}
