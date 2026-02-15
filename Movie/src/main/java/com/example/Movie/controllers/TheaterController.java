package com.example.Movie.controllers;

import com.example.Movie.entities.Theater;
import com.example.Movie.service.TheaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequiredArgsConstructor
@RestController
@RequestMapping("/theaters")
public class TheaterController {

    private final TheaterService theaterService;

    @PostMapping
    public Theater add(@RequestBody Theater theater){
        return theaterService.addTheater(theater);
    }
}
