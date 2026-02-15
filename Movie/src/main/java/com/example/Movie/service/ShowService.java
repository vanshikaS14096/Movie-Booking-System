package com.example.Movie.service;

import com.example.Movie.entities.Movie;
import com.example.Movie.entities.Show;
import com.example.Movie.entities.ShowSeat;
import com.example.Movie.entities.Theater;
import com.example.Movie.enums.SeatType;
import com.example.Movie.repositories.MovieRepository;
import com.example.Movie.repositories.ShowRepository;
import com.example.Movie.repositories.ShowSeatRepository;
import com.example.Movie.repositories.TheaterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final TheaterRepository theaterRepository;
    private final ShowSeatRepository showSeatRepository;

    public String addShow(Integer movieId, Integer theaterId, String time){

        Movie movie = movieRepository.findById(String.valueOf(movieId)).orElseThrow();
        Theater theater = theaterRepository.findById(String.valueOf(theaterId)).orElseThrow();

        Show show = new Show();
        show.setShowTime(time);
        show.setMovie(movie);
        show.setTheater(theater);

        showRepository.save(show);

        return "Show added";
    }

    public String createSeats(Integer showId){

        Show show = showRepository.findById(showId).orElseThrow();

        List<String> seats = List.of("A1","A2","A3","B1","B2","B3");

        for(String s : seats){
            ShowSeat seat = new ShowSeat();
            seat.setSeatNo(s);

            if(s.startsWith("A")){
                seat.setSeatType(SeatType.PREMIUM);
                seat.setPrice(300);
            }else{
                seat.setSeatType(SeatType.CLASSIC);
                seat.setPrice(150);
            }

            seat.setAvailable(true);
            seat.setShow(show);

            showSeatRepository.save(seat);
        }
        return "Seats created";
    }
}

