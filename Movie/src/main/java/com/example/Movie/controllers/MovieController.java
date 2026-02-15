package com.example.Movie.controllers;

import com.example.Movie.entities.Movie;
import com.example.Movie.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    @PostMapping
    public Movie add(@RequestBody Movie movie){
        return movieService.addMovie(movie);
    }

    @GetMapping
    public List<Movie> get(){
        return movieService.getMovies();
    }
}
