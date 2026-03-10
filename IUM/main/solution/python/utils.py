import numpy as np
import pandas as pd


# Function to clean and normalize ratings
def normalize_rating(rating):
    if pd.isna(rating):
        return np.nan  # Keep NaNs as they are

    rating = str(rating).strip().upper()  # Convert to uppercase and trim spaces

    # Standardize common ratings for country-based ratings
    rating_mappings = {
        'G': ['G', 'U', 'AL', 'ALL', 'ATP', 'SU', 'OK', 'GA', 'PG0', 'PG-0', 'FSK0', 'FSK-0', 'K-7', 'TV-Y7'],
        'PG': ['PG', 'PG-0', 'P', 'PG-10', 'PG10', 'APTA', 'PG12', 'PG-12', 'K-12', 'FSK12', '12E', '12PG', 'TV-PG'],
        'PG-13': ['PG-13', 'PG13', 'P-13', 'PG-14', 'PG14', '13+', 'RP13', 'PG-15', 'PG15', '13A', 'K-13', '12A', 'M/12'],
        'R': ['R', 'R-18', 'R18', 'R-16', 'R16', 'M/18', 'M18', 'R18+', 'R15', 'R-15', 'R-15+', 'M/14', 'R21', 'M-16', 'K-16'],
        'NC-17': ['NC-17', 'NC17', 'X', '18+', '18X', '18SG', 'C18', 'S', 'M-18', 'K-18', 'R-12', 'FSK16', 'NC16', '18A', '18PL', 'R13'],
        'Not Rated': ['NR', 'UR', 'UN', 'N/R', 'NOT RATED', 'NR-12', 'N-7', 'N-15', 'N-13', 'N-16', 'N/C', 'PM14', 'TVMA'],
    }

    # Check if the rating falls into one of these categories (country-specific ratings)
    for normalized, variants in rating_mappings.items():
        if rating in variants:
            return normalized

    # Handle Numeric Ratings (assuming it is an integer or float)
    if rating.replace('.', '', 1).isdigit():  # Handle both integers and floats
        try:
            num_rating = float(rating)  # Handle float and int types
            if num_rating <= 6:
                return "G"
            elif num_rating <= 12:
                return "PG"
            elif num_rating <= 15:
                return "PG-13"
            elif num_rating <= 17:
                return "R"
            else:
                return "NC-17"
        except ValueError:
            return "Not Rated"  # If there's an issue converting to float

    return "Not Rated"  # Return "Not Rated" for unrecognized ratings

# Function to convert fractions into numeric values
def convert_fraction_to_numeric(score):
    if isinstance(score, str) and '/' in score:
        numerator, denominator = score.split('/')
        try:
            numerator = float(numerator)
            denominator = float(denominator)
            # Check if the denominator is zero
            if denominator == 0:
                return pd.NA  # Return NaN if the denominator is zero
            return (numerator / denominator) * 10
        except ValueError:
            # If conversion fails, return NaN
            return pd.NA
    return pd.to_numeric(score, errors='coerce')


# Dictionary for standardization of country names
country_mapping = {
    "US": "United States",
    "USA": "United States",
    "UK": "United Kingdom",
    "South Korea": "Republic of Korea",
    "North Korea": "Democratic People's Republic of Korea",
    "Russia": "Russian Federation",
    "Bolivarian Republic of Venezuela": "Venezuela",
    "Syria": "Syrian Arab Republic",
    "Czechia": "Czech Republic",
    "USSR": "Soviet Union"
}