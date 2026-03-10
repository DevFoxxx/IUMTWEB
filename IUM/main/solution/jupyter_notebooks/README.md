# Large Scale Data Analytics - Movie Dataset

## Overview
This project provides an analysis of a large movie dataset, consisting of over 940,000 entries for movies and related data across various CSV files. The data spans multiple aspects of films, including actors, crew, countries of origin, releases, reviews, and more.

The project is designed to explore and analyze this data using Jupyter Notebooks, providing insights into movie statistics, ratings, actors, and geographical visualizations.

## Data Files

### Main Data Files:
- **movies.csv**: Contains over 940,000 entries. Columns:
  - `id`: Film ID (foreign key to other relations)
  - `name`: Title of the film
  - `date`: Release date
  - `tagline`: Slogan on the film poster
  - `description`: Short description of the film
  - `minute`: Duration in minutes
  - `rating`: Film rating

- **countries.csv**: Contains over 693,000 entries. Columns:
  - `id`: Film ID
  - `country`: Originating country of the film

- **actors.csv**: Over 5.7 million entries. Columns:
  - `id`: Film ID
  - `name`: Name of the actor
  - `role`: Character played

- **crew.csv**: Over 4.7 million entries. Columns:
  - `id`: Film ID
  - `role`: Role (e.g., director, producer)
  - `name`: Name of crew member

- **posters.csv**: Over 940,000 entries. Columns:
  - `id`: Film ID
  - `link`: URL to the original film poster

- **releases.csv**: Over 13 million entries. Columns:
  - `id`: Film ID
  - `country`: Country of release
  - `date`: Release date
  - `type`: Release type (e.g., theatrical, digital)
  - `rating`: Rating in the country

- **studios.csv**: Over 125,000 entries. Columns:
  - `ìd`: Studio ID
  - `studio`: Studio name

- **themes.csv**: Over 679,000 entries. Columns:
  - `id`: Theme ID
  - `theme`: Film theme

- **languages.csv**: Over 1mln entries. Columns:
  - `id`: Language ID
  - `type`: Language type (spoken, primary language)
  - `language`: Language name (e.g., English, Spanish, Chinese)

- **genres.csv**: Over 1mln entries. Columns:
  - `id`: Genre ID
  - `genre`: Movie genre (e.g., Adventure, Drama, Crime)

### Additional Data:
- **the_oscar_awards.csv**: Over 10,000 entries about Oscar candidates. Columns:
  - `year_film`: Year the film was issued
  - `year_ceremony`: Year of the award ceremony
  - `category`: Award category (e.g., actor, director)
  - `name`: Name of the individual
  - `film`: Film title
  - `winner`: Whether the person won the award

- **rotten_tomatoes_reviews.csv**: Over 1.1 million reviews. Columns:
  - `rotten_tomatoes_link`: URL of the Rotten Tomatoes page
  - `movie_title`: Title of the movie
  - `critic_name`: Name of the critic
  - `top_critic`: Whether the critic is a "top critic"
  - `publisher_name`: Where the review was published
  - `review_type`: Type of review (e.g., positive, negative)
  - `review_score`: Score given to the movie
  - `review_date`: Date of the review
  - `review_content`: Content of the review

## Project Description
This project leverages Jupyter Notebooks to analyze the dataset, providing insights into various aspects of the data. The analysis focuses on the following tasks:
- Exploring movie ratings, release dates, and geographical trends.
- Analyzing actor and crew contributions.
- Visualizing the data using multiple types of graphs, including geographical visualizations.

### Key Features:
- Data exploration and querying using pandas.
- A variety of visualizations (bar charts, line graphs, geographical maps).
- Insights into movie trends, actors, and crew roles.

## How to Use
1. Open the desired Jupyter Notebook file (`.ipynb`).
2. Run the notebook to view the analysis and visualizations.

## Requirements
To run the Jupyter Notebooks, make sure you have the following Python libraries installed:
- pandas
- matplotlib
- seaborn
- plotly
- geopandas (for geographical visualizations)

You can install them using pip:
```bash
pip install pandas matplotlib seaborn plotly geopandas