package com.booking.theater.repository;

import com.booking.theater.domain.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

 public interface TheatreRepository extends JpaRepository<Theater, Long> {
    List<Theater> findByCity(String city);
}
