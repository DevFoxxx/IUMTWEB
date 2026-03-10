# MovieVerse

### MovieVerse is a full-stack application that allows users to search, filter, and analyze rich movie datasets. Built for film enthusiasts and journalists, it offers an intuitive interface to easily navigate large-scale film information.

### Technologies Used

Frontend: HTML5, CSS3, Vanilla JavaScript
Backend: Node.js (Express.js), Java (Spring Boot)
Databases: MongoDB (NoSQL), PostgreSQL (Relational)
Data Visualization: Jupyter Notebooks (Python)
Data Cleaning and Analysis: Python (Pandas, Jupyter Notebooks)

## IUM

### Data Cleaning

The project begins with data cleaning and preprocessing using the Pandas library in Python. The initial datasets are provided as CSV files and include information about movies, actors, countries, crew members, languages, genres, themes, posters, release dates, studios, Oscar awards, and reviews.

Among these, reviews.csv is the only dynamic dataset, as it is updated more frequently.

The data preparation process involved:

Loading and parsing all CSV files
Handling missing values and duplicates
Standardizing data types and formats
Validating data consistency and referential integrity
Preparing cleaned datasets for ingestion into both SQL (PostgreSQL) and NoSQL (MongoDB) databases

### Data Analysis

Following the data cleaning phase, exploratory data analysis (EDA) was conducted to better understand the structure and distribution of the dataset. Using Python and Jupyter Notebooks, various statistical analyses and visualizations were generated, including like:

Distribution of movies over release years
Genre frequency and popularity
Country and language distributions
Correlations between ratings and genres
Analysis of Oscar award distributions across different categories
Review score distributions (Fresh vs Rotten)
The analysis provided valuable insights into the dataset, highlighted potential data quality issues, and supported the design of the filtering and querying functionalities later implemented in the backend.

Visualizations were created using libraries such as Matplotlib and Seaborn, helping to identify key patterns and trends within the movie industry data.

## IUM-TWEB

### Backend Architecture

The backend is designed following a microservices approach, separating static and dynamic data management into two distinct services:

Static Data Service (Spring Boot + PostgreSQL)
For managing stable, structured data such as movies, actors, crews, countries, genres, languages, studios, posters, release dates, and Oscar awards, a RESTful API was developed using Java (Spring Boot) connected to a PostgreSQL relational database. This service handles:

Storage and retrieval of core movie-related entities
Full CRUD operations for movies and related data
Advanced filtering and search functionality
Pagination support for scalable data access
Comprehensive API documentation generated with Swagger (OpenAPI 3)
Dynamic Data Service (Express.js + MongoDB)
For frequently updated data, specifically reviews, a separate microservice was implemented using Node.js (Express.js) and MongoDB as the NoSQL database. This service supports:

Storing Rotten Tomatoes reviews
Complex querying by movie or critic
Filtering based on review type (Fresh/Rotten), Top Critic status, and review date
Scalable pagination for large volumes of review data
Submission of new reviews
By separating the backend into distinct services, the system maintains high flexibility, scalability, and clearer responsibility boundaries between static and dynamic data domains.

### Central API Gateway (Express.js)

To simplify communication between the frontend and the backend services, a third server was developed using Express.js to act as a central API Gateway.

This main server:

Receives all requests from the frontend
Forwards requests related to static data to the Spring Boot / PostgreSQL service
Forwards requests related to dynamic data (reviews) to the Express / MongoDB service
Acts strictly as a lightweight router without implementing any additional business logic
Utilizes Axios for internal HTTP request forwarding between services
This architectural separation provides a clean and unified entry point for the frontend while keeping the backend services fully independent and modular.
