package com.example.Movie.entities;

import com.example.Movie.enums.SeatType;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.Id;
@Entity
@Data
public class ShowSeat {
    @Id
    @GeneratedValue
    private Integer id;

    private String seatNo;

    @Enumerated(EnumType.STRING)
    private SeatType seatType;

    private Integer price;

    private Boolean available;

    @ManyToOne
    private Show show;

    public void setAvailable(boolean b) {
    }

    public void setShow(Show show) {
    }

    public void setSeatType(SeatType seatType) {
    }

    public void setPrice(int i) {
    }

    public void setSeatNo(String s) {
    }
}


