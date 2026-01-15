package com.booking.movie.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="movie_id")
    private Long movieId;

    @Column(length = 100,nullable = false)
    private String title;

    @Column(length = 20,nullable = false)
    private String genre;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(length = 20,nullable = false)
    private String language;

    //Date is mutable
    //Includes time (you don’t need time here)
    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Enumerated(EnumType.STRING)
    @Column(length = 20,nullable = false)
    private MovieStatus status;






}
