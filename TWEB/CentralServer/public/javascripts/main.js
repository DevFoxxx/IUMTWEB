// public/js/searchPlaceholder.js

document.addEventListener('DOMContentLoaded', () => {
    const searchText = document.getElementById('searchText');
    if (!searchText) return;

    let placeholderTimeout;

    searchText.addEventListener('mouseover', () => {
        const text = 'Titanic, Di Caprio, Horror, Al Pacino…';
        let idx = 0;
        const tick = () => {
            if (idx <= text.length) {
                searchText.placeholder = text.substring(0, idx++);
                placeholderTimeout = setTimeout(tick, 50);
            }
        };
        clearTimeout(placeholderTimeout);
        tick();
    });

    searchText.addEventListener('mouseleave', () => {
        clearTimeout(placeholderTimeout);
        searchText.placeholder = 'Search';
    });

    const links = document.querySelectorAll('.route-data');

    links.forEach(link => {
        link.addEventListener('click', (e) => {
            e.preventDefault(); // prevent full page reload

            const routeValue = link.dataset.route;
            route({ route: routeValue }); // pass object, no title needed for navbar
        });
    });
});



function route({ route, title }) {
    if (!route) return;

    switch (route) {
        case 'home':
            history.pushState(null, '', '/');
            loadHome();
            break;
        case 'movies':
            history.pushState(null, '', '/movies');
            loadMovies();
            break;
        case 'details':
            if (!title) return;
            const encodedTitle = encodeURIComponent(title);
            history.pushState(null, '', `/details/${encodedTitle}`);
            console.log('routing ...')
            loadMovieDetails(title);
            break;
        default:
            console.warn('Unknown route:', route);
    }
}

function loadHome(){
    axios.get('/')
        .then(response => {
             document.getElementById('content').innerHTML = '';
        })
        .catch(error => {
            console.error("Error loading movies:", error);
        })

}

function loadMovies(page = 0) {
    console.log("loadMovies called");

    axios.get(`/movies?page=${page}`)
        .then((response) => {
            const movies = response.data;
            renderMovieList(movies, page); // Pass the page as well
        })
        .catch((error) => {
            console.error("Error loading movies:", error);
        });
}

function loadMovieDetails(title) {
    console.log("loadMovieDetails called");
    const encodedTitle = encodeURIComponent(title);
    axios.get(`/movies/${encodedTitle}`)
        .then((response) => {
            const movieDetails = response.data;
            renderMovieDetail(movieDetails);
        })
        .catch((error) => {
            console.error("Error loading movie details:", error);
        });
}
function dash(value) {
    return value ?? '–';
}

function createMovieCard(movie) {
    return `
    <div class="col-12 col-sm-6 col-md-4 col-lg-3">
        <div class="card h-100 shadow-sm" data-route="details" data-title="${dash(movie.name)}">
            ${movie.link ? `
                <img src="${dash(movie.link)}"
                     class="card-img-top"
                     alt="Poster of ${dash(movie.name)}"
                     onerror="this.style.display='none'">
            ` : ''}

            <div class="card-body" id="filmCard">
                <h5 class="card-title">
                    ${dash(movie.name)} ${movie.year ? `(${dash(movie.year)})` : ''}
                </h5>

                ${movie.tagline ? `<h6 class="card-subtitle mb-2 text-muted">${dash(movie.tagline)}</h6>` : ''}
                ${movie.description ? `<p class="card-text clamp-3"><strong>Description:</strong> ${dash(movie.description)}</p>` : ''}
                ${movie.minute ? `<p class="card-text"><strong>Duration:</strong> ${dash(movie.minute)} min</p>` : ''}
                ${movie.rating ? `<p class="card-text"><strong>Rating:</strong> ${dash(movie.rating)}</p>` : ''}
            </div>
        </div>
    </div>
    `;
}

function renderMovieList(movies, page = 0, size = 50) {
    const container = document.getElementById('content');
    if (!container) return;

    const grid = `
        <h2 class="my-4">Available Movies</h2>
        <div class="container">
            <div class="row row-cols-1 row-cols-sm-2 row-cols-lg-3 g-3 equal-cols">
                ${movies.map(movie => createMovieCard(movie)).join('')}
            </div>
        </div>
    `;

    const pagination = `
        <nav class="mt-4">
            <ul class="pagination justify-content-center">
                <li class="page-item ${page <= 0 ? 'disabled' : ''}">
                    <a class="page-link" href="#" data-page="${page - 1}">&laquo; Prev</a>
                </li>
                <li class="page-item disabled"><span class="page-link">Page ${page + 1}</span></li>
                <li class="page-item ${movies.length < size ? 'disabled' : ''}">
                    <a class="page-link" href="#" data-page="${page + 1}">Next &raquo;</a>
                </li>
            </ul>
        </nav>
    `;

    container.innerHTML = grid + pagination;

    // Handle pagination button clicks
    document.querySelectorAll('.page-link[data-page]').forEach(link => {
        link.addEventListener('click', (e) => {
            e.preventDefault();
            const newPage = parseInt(e.target.getAttribute('data-page'));
            loadMovies(newPage); // Call the loader with new page number
        });
    });

// Select all cards
    const cards = document.querySelectorAll('.card');

    cards.forEach(card => {
        card.addEventListener('click', (e) => {
            e.preventDefault();
            const titleElement = card.querySelector('.card-title');
            const movieTitle = titleElement?.textContent.trim().replace(/\s*\(\d{4}\)$/, '');

            console.log('Clicked movie title:', movieTitle);

            const routeValue = card.dataset.route;
            const titleValue = card.dataset.title;

            route({ route: routeValue, title: titleValue });
        });
    });
}

function renderMovieDetail(movie) {
    const content = document.getElementById('content');
    content.innerHTML = `
        <h2 class="my-4">${movie.name} (${movie.year})</h2>
        <div class="card mb-4 shadow">
            <div class="row g-0">
                <div class="col-md-4">
                    <img src="${movie.link}" class="img-fluid rounded-start" alt="Poster of ${movie.name}">
                </div>
                <div class="col-md-8">
                    <div class="card-body">
                        <h5 class="card-title">${movie.name}</h5>
                        <p class="card-text"><strong>Description:</strong> ${movie.description}</p>
                        <p class="card-text"><strong>Duration:</strong> ${movie.minute} min</p>
                        ${movie.tagline ? `<p class="card-text"><strong>Tagline:</strong> ${movie.tagline}</p>` : ''}
                        <a class="btn btn-secondary mt-2" href="#" id="backToList">← Back to movie list</a>
                    </div>
                </div>
            </div>
        </div>

        ${movie.actors && movie.actors.length ? `
        <div class="mt-4">
            <h4>Cast</h4>
            <ul class="list-group">
                ${movie.actors.map(actor => `
                    <li class="list-group-item d-flex justify-content-between align-items-center">
                        <span>${actor.name}</span>
                        <span class="text-muted">${actor.role || "Unknown Role"}</span>
                    </li>
                `).join('')}
            </ul>
        </div>
        ` : ''}
        
        ${movie.reviews && movie.reviews.length ? `
        <div class="mt-5">
            <h4>Reviews</h4>
            <ul id="review-block" class="list-group">
                ${movie.reviews.map(review => `
                    <li class="list-group-item review-item">
                        <strong>${review.critic_name}</strong>: ${review.review_content}
                    </li>
                `).join('')}
            </ul>
        </div>
        ` : ''}
        
                
        <div class="mt-5">
            <h4>Leave a Review</h4>
            <form id="reviewForm">
                <div class="mb-3">
                    <label for="criticName" class="form-label">Your Name</label>
                    <input type="text" class="form-control" id="criticName" required>
                </div>
                <div class="mb-3">
                    <label for="reviewContent" class="form-label">Your Review</label>
                    <textarea class="form-control" id="reviewContent" rows="3" required></textarea>
                </div>
                <button type="submit" class="btn btn-primary">Submit Review</button>
            </form>
        </div>
    `;

    document.getElementById('backToList').addEventListener('click', (e) => {
        e.preventDefault();
        history.pushState(null, '', '/movies');
        loadMovies(); // Fetch and re-render the movie list
    });

    // Handle review form submission
    document.getElementById('reviewForm').addEventListener('submit', async (e) => {
        e.preventDefault();

        const criticName = document.getElementById('criticName').value.trim();
        const reviewContent = document.getElementById('reviewContent').value.trim();
        const movieTitle = movie.name.trim();

        try {
            const response = await axios.post(`/movies/details`, {
                movie_title: movieTitle,
                critic_name: criticName,
                review_content: reviewContent
            });

            alert("Review submitted!");
            document.getElementById('reviewForm').reset();
            const new_review = response.data;
            const review_block=document.getElementById('review-block');
            const review_item = document.createElement('li');
            review_item.classList.add('list-group-item','review-item');
            review_item.innerHTML = `<strong>${new_review.critic_name}</strong>: ${new_review.review_content}`;
            review_block.appendChild(review_item);


        } catch (error) {
            console.error("Error submitting review:", error);
            alert("Failed to submit review.");
        }
    });
}