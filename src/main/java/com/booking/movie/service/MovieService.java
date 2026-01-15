package com.booking.movie.service;

import com.booking.movie.domain.Movie;
import com.booking.movie.domain.MovieStatus;
import com.booking.movie.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    public List<Movie> getActiveMovies(){

        return  movieRepository.findByStatus(MovieStatus.ACTIVE);
    }

    public Integer durationOfMovie(Long movieID){
        Movie movie =  movieRepository.findById(movieID).
                orElseThrow(()->
                        new IllegalArgumentException("movie not found"));

        return movie.getDurationMinutes();

    }
}
