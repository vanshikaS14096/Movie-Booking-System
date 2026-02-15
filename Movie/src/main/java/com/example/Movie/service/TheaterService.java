package com.example.Movie.service;

import com.example.Movie.entities.Theater;
import com.example.Movie.repositories.TheaterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
@RequiredArgsConstructor
@Service
public class TheaterService {

    private final TheaterRepository theaterRepository;

    public Theater addTheater(Theater theater){
        return theaterRepository.save(theater);
    }
}
