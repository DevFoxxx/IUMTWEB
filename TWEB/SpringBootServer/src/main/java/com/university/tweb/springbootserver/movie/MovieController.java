package com.university.tweb.springbootserver.movie;

import com.university.tweb.springbootserver.DTOs.MovieWithDetailsDTO;
import com.university.tweb.springbootserver.DTOs.MovieWithPosterDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Optional;

/**
 * REST controller for handling movie-related HTTP requests.
 * Provides endpoints to retrieve movies with poster information.
 */
@RestController
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    /**
     * Retrieves a paginated list of movies with poster information.
     *
     * @param page the page number to retrieve (default is 0)
     * @param size the number of items per page (default is 100)
     * @return list of movies with poster data
     */
    @GetMapping()
    public List<MovieWithPosterDTO> getMovies(@RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "100") int size) {
        return movieService.getAllMovies(page,size);
    }

    @GetMapping(value = "/details",produces = MediaType.APPLICATION_JSON_VALUE)
    public MovieWithDetailsDTO getMovieDetails(@RequestParam String movieTitle) {
        long movieId = movieService.getMovieIdByTitle(movieTitle);
        MovieWithDetailsDTO movie = movieService.getMovieWithAllDetailsById(movieId);
        return movie;
    }

    /**
     * Performs an advanced movie search using optional filters such as title query,
     * year range, rating range, and duration range. Supports pagination.
     *
     * @param query     optional text query to match movie titles or descriptions
     * @param yearMin   optional minimum release year filter
     * @param yearMax   optional maximum release year filter
     * @param ratingMin optional minimum rating filter
     * @param ratingMax optional maximum rating filter
     * @param minuteMin optional minimum duration in minutes
     * @param minuteMax optional maximum duration in minutes
     * @param page      the page number to retrieve (default is 0)
     * @param size      the number of items per page (default is 100)
     * @return list of movies with poster data that match the given filters
     */
    @GetMapping("/search")
    public List<MovieWithPosterDTO> searchMovies(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) Integer yearMin,
            @RequestParam(required = false) Integer yearMax,
            @RequestParam(required = false) Double ratingMin,
            @RequestParam(required = false) Double ratingMax,
            @RequestParam(required = false) Integer minuteMin,
            @RequestParam(required = false) Integer minuteMax,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size) {

        return movieService.searchMoviesAdvancedWithPoster(
                query, yearMin, yearMax, ratingMin, ratingMax, minuteMin, minuteMax, page, size
        );
    }
}