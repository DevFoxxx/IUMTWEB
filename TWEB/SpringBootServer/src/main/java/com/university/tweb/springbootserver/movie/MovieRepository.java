package com.university.tweb.springbootserver.movie;

import com.university.tweb.springbootserver.DTOs.MovieWithDetailsDTO;
import com.university.tweb.springbootserver.DTOs.MovieWithPosterDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for accessing Movie entities and performing database operations.
 */
@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    /**
     * Finds movies by exact name match.
     *
     * @param name the name of the movie to search for
     * @return list of movies matching the provided name
     */
    @Query("SELECT s FROM Movie s WHERE s.name = :name")
    List<Movie> findByNameContainingIgnoreCase(String name);
    /**
     * Returns id of a given movie name.
     *
     * @param name the name of the movie to search for
     * @return id of the specified movie name
     */
    @Query("SELECT s.id FROM Movie s WHERE s.name = :name")
    Optional<Long> findIdByNameContainingIgnoreCase(String name);

    /**
     * Retrieves all movies.
     *
     * @return list of all movies
     */
    List<Movie> findAll();

    /**
     * Retrieves all movies with pagination support.
     *
     * @param pageable pagination information
     * @return paginated list of movies
     */
    Page<Movie> findAll(Pageable pageable);

    /**
     * Retrieves all movies along with their poster information.
     * The result is mapped into MovieWithPosterDTO objects.
     *
     * @param pageable pagination information
     * @return paginated list of movies with poster data
     */
    @Query("""
    SELECT new com.university.tweb.springbootserver.DTOs.MovieWithPosterDTO(
        m.id, m.name, m.year, m.tagline, m.description, m.minute, m.rating, m.poster.link
    )
    FROM Movie m
    order by m.name 
""")
    Page<MovieWithPosterDTO> findAllMoviesWithPoster(Pageable pageable);

    @Query("""
    SELECT new com.university.tweb.springbootserver.DTOs.MovieWithDetailsDTO(
        m.id, m.name, m.year, m.tagline, m.description,
        m.minute, m.rating, p.link, null, g.genre
    )
    FROM Movie m
    LEFT JOIN m.poster p
    LEFT JOIN m.genre g
    WHERE m.id = :id
""")
    Optional<MovieWithDetailsDTO> findMovieDetailsWithoutActors(@Param("id") long id);

    @Query("""
    SELECT new com.university.tweb.springbootserver.DTOs.MovieWithPosterDTO(
        m.id, m.name, m.year, m.tagline, m.description, m.minute, m.rating, p.link
    )
    FROM Movie m
    LEFT JOIN m.poster p
    WHERE (:query IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :query, '%')))
      AND (:yearMin IS NULL OR m.year >= :yearMin)
      AND (:yearMax IS NULL OR m.year <= :yearMax)
      AND (:ratingMin IS NULL OR m.rating >= :ratingMin)
      AND (:ratingMax IS NULL OR m.rating <= :ratingMax)
      AND (:minuteMin IS NULL OR m.minute >= :minuteMin)
      AND (:minuteMax IS NULL OR m.minute <= :minuteMax)
    ORDER BY m.name
""")
    Page<MovieWithPosterDTO> searchMoviesAdvancedWithPoster(
            @Param("query") String query,
            @Param("yearMin") Integer yearMin,
            @Param("yearMax") Integer yearMax,
            @Param("ratingMin") Double ratingMin,
            @Param("ratingMax") Double ratingMax,
            @Param("minuteMin") Integer minuteMin,
            @Param("minuteMax") Integer minuteMax,
            Pageable pageable
    );
}