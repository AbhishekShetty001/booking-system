package com.booking.booking.repository;

import com.booking.booking.domain.BookingSeat;
import com.booking.booking.domain.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {

    List<BookingSeat> findByBooking_BookingId(Long bookingId);

    boolean existsBySeat_SeatIdAndBooking_Show_ShowIdAndBooking_Status(
            Long seatId,
            Long showId,
            BookingStatus status
    );

    List<BookingSeat> findByBooking_BookingIdIn(List<Long> bookingIds);

}
