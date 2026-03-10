package com.university.tweb.springbootserver.DTOs;


import java.util.List;

public class MovieWithDetailsDTO {
    private Long id;
    private String name;
    private Integer year;
    private String tagline;
    private String description;
    private Integer minute;
    private Double rating;
    private String link;
    private List<ActorDTO> actors;
    private String genre;

    public MovieWithDetailsDTO(Long id, String name, Integer year, String tagline, String description,
                               Integer minute, Double rating, String link, List<ActorDTO> actors, String genre) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.tagline = tagline;
        this.description = description;
        this.minute = minute;
        this.rating = rating;
        this.link = link;
        this.actors = actors;
        this.genre = genre;
    }

    public void setActors(List<ActorDTO> actors) {
        this.actors = actors;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getYear() {
        return year;
    }

    public String getTagline() {
        return tagline;
    }

    public String getDescription() {
        return description;
    }

    public Integer getMinute() {
        return minute;
    }

    public Double getRating() {
        return rating;
    }

    public String getLink() {
        return link;
    }

    public List<ActorDTO> getActors() {
        return actors;
    }

    public String getGenre() {
        return genre;
    }
}