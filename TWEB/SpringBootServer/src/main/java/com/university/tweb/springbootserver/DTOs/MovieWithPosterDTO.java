package com.university.tweb.springbootserver.DTOs;

/**
 * Data Transfer Object (DTO) representing a movie along with its poster link.
 * Contains movie details combined with the poster information.
 */
public class MovieWithPosterDTO {

    /** Unique identifier of the movie. */
    private Long id;

    /** Title of the movie. */
    private String name;

    /** Release year of the movie. */
    private Integer year;

    /** Tagline of the movie. */
    private String tagline;

    /** Short description of the movie */
    private String description;

    /** Duration of the movie in minutes. */
    private Integer minute;

    /** Rating score of the movie. */
    private Double rating;

    /** Link to the movie poster image. */
    private String link;

    /**
     * Constructs a MovieWithPosterDTO object with all fields.
     *
     * @param id unique identifier of the movie
     * @param name title of the movie
     * @param year release year
     * @param tagline promotional tagline
     * @param description short description
     * @param minute duration in minutes
     * @param rating average rating score
     * @param link to the poster image
     */
    public MovieWithPosterDTO(Long id, String name, Integer year, String tagline, String description, Integer minute, Double rating, String link) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.tagline = tagline;
        this.description = description;
        this.minute = minute;
        this.rating = rating;
        this.link = link;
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
     * Gets the title of the movie.
     *
     * @return movie title
     */
    public String getName() {
        return name;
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
     * Gets the tagline of the movie.
     *
     * @return movie tagline
     */
    public String getTagline() {
        return tagline;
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
     * Gets the duration of the movie in minutes.
     *
     * @return movie duration
     */
    public Integer getMinute() {
        return minute;
    }

    public Double getRating() {
        return rating;
    }

    /**
     * Gets the rating score of the movie.
     *
     * @return movie rating score
     */
    public String getLink() {
        return link;
    }
}