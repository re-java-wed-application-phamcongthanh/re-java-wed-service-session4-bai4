package com.example.baithuchanhsession4.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1")
public class MovieController {

    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie(String movieId, String title, String genre, double rating) {
             this.movieId = movieId;
             this.title = title;
             this.genre = genre;
             this.rating = rating;
        }

        public String getMovieId() { return movieId; }
        public void setMovieId(String movieId) { this.movieId = movieId; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getGenre() { return genre; }
        public void setGenre(String genre) { this.genre = genre; }

        public double getRating() { return rating; }
        public void setRating(double rating) { this.rating = rating; }
    }

    private List<Movie> getMockMovies() {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        return movies;
    }

    // Tình huống B: Lọc danh sách phim theo thể loại
    @GetMapping("/movies")
    public List<Movie> getMovies(@RequestParam(required = false) String genre) {
        List<Movie> allMovies = getMockMovies();
        if (genre != null && !genre.trim().isEmpty()) {
            return allMovies.stream()
                    .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                    .collect(Collectors.toList());
        }
        return allMovies;
    }

    // Tình huống A: Xem chi tiết bộ phim theo ID
    @GetMapping("/movies/{id}")
    public Movie getMovieById(@PathVariable("id") String id) {
        return getMockMovies().stream()
                .filter(movie -> movie.getMovieId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null); 
    }
}
