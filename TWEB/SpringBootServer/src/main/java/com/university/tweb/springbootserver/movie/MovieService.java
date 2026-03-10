package com.university.tweb.springbootserver.movie;


import com.university.tweb.springbootserver.DTOs.ActorDTO;
import com.university.tweb.springbootserver.DTOs.MovieWithDetailsDTO;
import com.university.tweb.springbootserver.DTOs.MovieWithPosterDTO;
import com.university.tweb.springbootserver.actor.ActorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for managing Movie entities.
 * Provides methods for retrieving, searching, saving and deleting movies.
 */
@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private ActorRepository actorRepository;

    /**
     * Retrieves a paginated list of movies with their poster information.
     *
     * @param page the page number to retrieve
     * @param size the number of items per page
     * @return list of movies with poster data
     */
    public List<MovieWithPosterDTO> getAllMovies(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MovieWithPosterDTO> resultPage = movieRepository.findAllMoviesWithPoster(pageable);
        return resultPage.getContent();
    }

    /**
     * Retrieves a paginated list of movies with poster data that match advanced search filters.
     * Filters include title query, year range, rating range, and duration range.
     *
     * @param query      optional text query to filter movies by title or description
     * @param yearMin    optional minimum release year
     * @param yearMax    optional maximum release year
     * @param ratingMin  optional minimum average rating
     * @param ratingMax  optional maximum average rating
     * @param minuteMin  optional minimum movie duration in minutes
     * @param minuteMax  optional maximum movie duration in minutes
     * @param page       the page number to retrieve (zero-based)
     * @param size       the number of items per page
     * @return a list of {@link MovieWithPosterDTO} matching the specified filters
     */
    public List<MovieWithPosterDTO> searchMoviesAdvancedWithPoster(String query,
                                                                   Integer yearMin, Integer yearMax,
                                                                   Double ratingMin, Double ratingMax,
                                                                   Integer minuteMin, Integer minuteMax,
                                                                   int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MovieWithPosterDTO> resultPage = movieRepository.searchMoviesAdvancedWithPoster(
                query, yearMin, yearMax, ratingMin, ratingMax, minuteMin, minuteMax, pageable
        );
        return resultPage.getContent();
    }

    public MovieWithDetailsDTO getMovieWithAllDetailsById(Long id) {
        MovieWithDetailsDTO movie = movieRepository.findMovieDetailsWithoutActors(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        List<ActorDTO> actors = actorRepository.findAllByMovieId(id);
        movie.setActors(actors);

        return movie;
    }
    /**
     * Retrieves a movie by its ID.
     *
     * @param id the ID of the movie
     * @return optional containing the movie if found, or empty if not found
     */
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }


    /**
     * Searches for movies by title.
     *
     * @param title the title to search for
     * @return list of movies matching the title
     */
    public List<Movie> searchByTitle(String title) {
        return movieRepository.findByNameContainingIgnoreCase(title);
    }

    /**
     * Saves a new movie or updates an existing one.
     *
     * @param movie the movie to save
     * @return the saved movie
     */
    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    /**
     * Deletes a movie by its ID.
     *
     * @param id the ID of the movie to delete
     */
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    public Long getMovieIdByTitle(String title) {
        return movieRepository.findIdByNameContainingIgnoreCase(title)
                .orElseThrow(() -> new EntityNotFoundException("Movie not found with title: " + title));
    }
}