package com.example.Movie.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import lombok.Data;
import org.springframework.data.annotation.Id;
@Data
@Entity
public class User {


        @Id
        @GeneratedValue
        private Integer id;

        private String name;
        private String email;


}
