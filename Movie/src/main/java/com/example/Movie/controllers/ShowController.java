package com.example.Movie.controllers;

import com.example.Movie.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RequiredArgsConstructor
@RestController
@RequestMapping("/shows")
public class ShowController {

    private final ShowService showService;

    @PostMapping
    public String addShow(@RequestParam Integer movieId,
                          @RequestParam Integer theaterId,
                          @RequestParam String time){

        return showService.addShow(movieId, theaterId, time);
    }

    @PostMapping("/{id}/seats")
    public String createSeats(@PathVariable Integer id){
        return showService.createSeats(id);
    }
}
