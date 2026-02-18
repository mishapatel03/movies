package org.example.movies.controller;

import org.example.movies.model.Movie;
import org.example.movies.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    // API 1: Without query params
    @GetMapping
    public List<Movie> getAllMovies() throws Exception {
        return movieService.getAllMovies();
    }

    // API 2: With query params
    @GetMapping("/search")
    public List<Movie> searchMovies(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String year) {

        return movieService.searchMovies(page, title, year);
    }
}