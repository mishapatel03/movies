package org.example.movies.service;

import org.example.movies.model.Movie;
import org.example.movies.model.MovieResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

@Service
public class MovieService {

    private static final String BASE_URL =
            "https://jsonmock.hackerrank.com/api/moviesdata/search/";

    @Autowired
    private RestTemplate restTemplate;

    // Method 1: Fetch ALL pages using multithreading
    public List<Movie> getAllMovies() throws Exception {

        MovieResponse firstPage =
                restTemplate.getForObject(BASE_URL + "?page=1", MovieResponse.class);

        int totalPages = firstPage.getTotal_pages();

        ExecutorService executor = Executors.newFixedThreadPool(5);
        List<Future<List<Movie>>> futures = new ArrayList<>();

        for (int i = 1; i <= totalPages; i++) {
            int page = i;

            futures.add(executor.submit(() -> {
                MovieResponse response =
                        restTemplate.getForObject(BASE_URL + "?page=" + page,
                                MovieResponse.class);
                return response.getData();
            }));
        }

        List<Movie> allMovies = new ArrayList<>();

        for (Future<List<Movie>> future : futures) {
            allMovies.addAll(future.get());
        }

        executor.shutdown();

        return allMovies;
    }

    // Method 2: With query parameters
    public List<Movie> searchMovies(Integer page, String title, String year) {

        StringBuilder url = new StringBuilder(BASE_URL + "?");

        if (page != null)
            url.append("page=").append(page).append("&");

        if (title != null)
            url.append("Title=").append(title).append("&");

        if (year != null)
            url.append("Year=").append(year);

        MovieResponse response =
                restTemplate.getForObject(url.toString(), MovieResponse.class);

        return response.getData();
    }
}