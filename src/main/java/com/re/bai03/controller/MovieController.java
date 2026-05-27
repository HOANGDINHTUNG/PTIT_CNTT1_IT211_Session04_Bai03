package com.re.bai03.controller;

import com.re.bai03.entity.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class MovieController {

    private final List<Movie> movies = new ArrayList<>();

    public MovieController() {

        movies.add(new Movie(
                "M001",
                "Inception",
                "Sci-Fi",
                8.8
        ));

        movies.add(new Movie(
                "M002",
                "Parasite",
                "Drama",
                8.6
        ));

        movies.add(new Movie(
                "M003",
                "Interstellar",
                "Sci-Fi",
                8.7
        ));
    }

    @GetMapping("/movies/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {

        for (Movie movie : movies) {
            if (movie.getMovieId().equals(movieId)) {
                return movie;
            }
        }

        return null;
    }

    @GetMapping("/movies")
    public List<Movie> getMoviesByGenre(
            @RequestParam String genre
    ) {

        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {

            if (movie.getGenre().equalsIgnoreCase(genre)) {
                result.add(movie);
            }
        }

        return result;
    }
}