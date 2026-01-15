package com.booking.theater.repository;

import com.booking.theater.domain.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen, Long> {
    List<Screen> findByTheatre_TheatreId(Long theatreId);
}
