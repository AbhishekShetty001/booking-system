package com.booking.show.repository;


import com.booking.show.domain.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    List<Show> findByMovie_MovieIdAndShowDate(Long movieId, LocalDate showDate);

    List<Show> findByScreen_ScreenIdAndShowDate(Long screenId, LocalDate showDate);
}

