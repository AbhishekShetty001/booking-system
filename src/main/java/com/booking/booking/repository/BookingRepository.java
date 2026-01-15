package com.booking.booking.repository;

import com.booking.booking.domain.Booking;
import com.booking.booking.domain.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUser_UserId(Long userId);

    List<Booking> findByShowId(Long showId);

    List<Booking> findByShow_ShowIdAndStatus(Long showId, BookingStatus status);



    Optional<Booking> findByBookingIdAndStatus(Long bookingId, BookingStatus status);
}
