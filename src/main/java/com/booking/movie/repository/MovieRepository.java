package com.booking.movie.repository;

import com.booking.movie.domain.Movie;
import com.booking.movie.domain.MovieStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByStatus(MovieStatus status);
}
