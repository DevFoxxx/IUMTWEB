package com.university.tweb.springbootserver.movie;

import com.university.tweb.springbootserver.actor.Actor;
import com.university.tweb.springbootserver.genre.Genre;
import com.university.tweb.springbootserver.poster.Poster;
import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

/**
 * Represents a movie entity stored in the database.
 * This class maps to the 'movie' table and stores basic information about a movie,
 * including its title, release year, tagline, description, duration, and rating.
 */
@Entity
@Table(name = "movie")
public class Movie {

    /** Unique identifier for the movie (primary key). */
    @Id
    private Long id;

    /** Title of the movie. */
    @Column(name = "name")
    private String name;

    /** Year the movie was released. */
    @Column(name = "year")
    private Integer year;

    /** Promotional tagline of the movie. */
    @Column(name = "tagline")
    private String tagline;

    /** Short description of the movie. */
    @Column(name = "description",columnDefinition = "TEXT")
    private String description;

    /** Duration of the movie in minutes. */
    @Column(name = "minute")
    private Integer minute;

    /** Age Classification. */
    @Column(name = "rating")
    private Double rating;
    /** Represents the list of actors associated with this movie. */
    @OneToMany(mappedBy = "movie", fetch = FetchType.LAZY)
    private List<Actor> actors;
    /** Represents the poster associated with this movie.
     */
    @OneToOne(mappedBy = "movie", fetch = FetchType.LAZY)
    private Poster poster;
    /** Represents the genre linked exclusively to this movie.*/
    @OneToOne(mappedBy = "movie", fetch = FetchType.LAZY)
    private Genre genre;

    /**
     * Constructs a Movie object with all fields.
     *
     * @param id unique identifier of the movie
     * @param name title of the movie
     * @param year release year
     * @param tagline promotional tagline
     * @param description short description
     * @param minute duration in minutes
     * @param rating Age classification
     */
    public Movie(Long id, String name, Integer year, String tagline, String description, Integer minute, Double rating) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.tagline = tagline;
        this.description = description;
        this.minute = minute;
        this.rating = rating;
    }

    /**
     * Default constructor required by JPA.
     */
    public Movie() {
    }

    /**
     * Gets the unique identifier of the movie.
     *
     * @return movie ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the movie.
     *
     * @param id movie ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the title of the movie.
     *
     * @return movie title
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the title of the movie.
     *
     * @param name movie title
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the release year of the movie.
     *
     * @return release year
     */
    public Integer getYear() {
        return year;
    }

    /**
     * Sets the release year of the movie.
     *
     * @param year release year
     */
    public void setYear(Integer year) {
        this.year = year;
    }

    /**
     * Gets the tagline of the movie.
     *
     * @return movie tagline
     */
    public String getTagline() {
        return tagline;
    }

    /**
     * Sets the tagline of the movie.
     *
     * @param tagline movie tagline
     */
    public void setTagline(String tagline) {
        this.tagline = tagline;
    }

    /**
     * Gets the description of the movie.
     *
     * @return movie description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the movie.
     *
     * @param description movie description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the duration of the movie in minutes.
     *
     * @return movie duration in minutes
     */
    public Integer getMinute() {
        return minute;
    }

    /**
     * Sets the duration of the movie in minutes.
     *
     * @param minute movie duration in minutes
     */
    public void setMinute(Integer minute) {
        this.minute = minute;
    }

    /**
     * Gets the rating score of the movie.
     *
     * @return movie rating score
     */
    public Double getRating() {
        return rating;
    }

    /**
     * Sets the rating score of the movie
     *
     * @param rating movie rating score
     */
    public void setRating(Double rating) {
        this.rating = rating;
    }
}