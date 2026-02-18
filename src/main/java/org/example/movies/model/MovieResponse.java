package org.example.movies.model;

import java.util.List;

public class MovieResponse {

    private int page;
    private int per_page;
    private int total;
    private int total_pages;
    private List<Movie> data;

    public MovieResponse() {
    }

    public int getTotal_pages() {
        return total_pages;
    }

    public List<Movie> getData() {
        return data;
    }
}