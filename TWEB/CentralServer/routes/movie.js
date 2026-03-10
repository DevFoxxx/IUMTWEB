const express = require('express');
const axios = require("axios");

const router = express.Router();

/**
 * @swagger
 * /:
 *   get:
 *     summary: Proxy to fetch movies from external service
 *     description: Returns a list of movies from an external API using pagination
 *     parameters:
 *       - in: query
 *         name: page
 *         required: false
 *         schema:
 *           type: integer
 *           minimum: 0
 *         description: Page number for pagination (default is 0)
 *     responses:
 *       200:
 *         description: Successfully retrieved movies from external service
 *         content:
 *           application/json:
 *             schema:
 *               type: array
 *               items:
 *                 type: object
 *       500:
 *         description: Error occurred while fetching movies
 */

router.get('/', async function (req, res) {
    const page = parseInt(req.query.page) || 0;
    const size = 50;

    try {
        const movies = await axios.get(`http://localhost:8081/movies?page=${page}&size=${size}`);
        return res.send(movies.data );
    } catch (error) {
        console.error(error);

    }
});



router.get('/:movieTitle', async function (req, res) {
    try {
        const encodedTitle = encodeURIComponent(req.params.movieTitle);

        // Fetch movie details first (required)
        const movieResponse = await axios.get(`http://localhost:8081/movies/details?movieTitle=${encodedTitle}`);

        // Try to fetch reviews, but handle 404 separately
        let reviewData = [];
        try {
            const reviewResponse = await axios.get(`http://localhost:3001/reviews/${encodedTitle.trim()}`);
            reviewData = reviewResponse.data;
        } catch (reviewError) {
            if (reviewError.response && reviewError.response.status === 404) {
                // No reviews found — just return an empty array
                reviewData = [];
            } else {
                // Other errors (e.g. network issue, server down)
                throw reviewError;
            }
        }

        // Combine both responses into one object
        const combinedData = {
            ...movieResponse.data,
            reviews: reviewData
        };

        return res.send(combinedData);

    } catch (error) {
        console.error(error);
        return res.status(500).json({ message: 'Error fetching movie data' });
    }
});


router.post('/details', async (req, res) => {
    const { movie_title, critic_name, review_content } = req.body;

    if (!movie_title || !critic_name || !review_content) {
        return res.status(400).json({ error: "All fields are required." });
    }
    try {
        const response = await axios.post(`http://localhost:3001/reviews`, {
            movie_title,
            critic_name,
            review_content
        });

        // Access the updated movie or review response
        const insertedReview = response.data;
        return res.send(insertedReview);
        // You can use updatedMovie as needed
    } catch (error) {
        console.error("Error submitting review:", error);
    }
});


router.get('/search', async function (req, res) {
    const {
        q,
        yearMin,
        yearMax,
        ratingMin,
        ratingMax,
        minuteMin,
        minuteMax,
        page = 0,
        size = 100
    } = req.query;

    // Construct query params for Spring Boot backend
    const params = new URLSearchParams();

    if (q) params.append('query', q);
    if (yearMin) params.append('yearMin', yearMin);
    if (yearMax) params.append('yearMax', yearMax);
    if (ratingMin) params.append('ratingMin', ratingMin);
    if (ratingMax) params.append('ratingMax', ratingMax);
    if (minuteMin) params.append('minuteMin', minuteMin);
    if (minuteMax) params.append('minuteMax', minuteMax);
    params.append('page', page);
    params.append('size', size);

    try {
        const response = await axios.get(`http://localhost:8081/movies/search?${params.toString()}`);
        const movies = response.data;

        res.json({
            movies,
            filters: {
                query: q,
                yearMin,
                yearMax,
                ratingMin,
                ratingMax,
                minuteMin,
                minuteMax
            },
            page: parseInt(page),
            size: parseInt(size),
            count: movies.length
        });
    } catch (error) {
        console.error('Error fetching movies from Spring Boot:', error.message);
        res.status(500).json({
            error: 'Errore durante la ricerca dei film',
            details: error.message
        });
    }
});

module.exports = router;