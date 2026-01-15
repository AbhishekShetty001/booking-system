package com.booking.show.service;

import com.booking.show.domain.Show;
import com.booking.show.repository.ShowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;

    // 1. Shows for a movie on a given date
    public List<Show> getShowsForMovieOnDate(Long movieId, LocalDate showDate) {
        return showRepository.findByMovie_MovieIdAndShowDate(movieId, showDate);
    }

    // 2. Shows running on a specific screen on a given date
    public List<Show> getShowsForScreenOnDate(Long screenId, LocalDate showDate) {
        return showRepository.findByScreen_ScreenIdAndShowDate(screenId, showDate);
    }

    // 3. Base price of a specific show
    public Integer getBasePriceForShow(Long showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new IllegalArgumentException("Show not found"));
        return show.getBasePrice();
    }

    // 4. Start time of a show
    public LocalTime getShowStartTime(Long showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new IllegalArgumentException("Show not found"));
        return show.getStartTime();
    }

    // 5. End time of a show
    public LocalTime getShowEndTime(Long showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new IllegalArgumentException("Show not found"));
        return show.getEndTime();
    }
}
