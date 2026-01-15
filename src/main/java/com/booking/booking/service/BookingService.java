package com.booking.booking.service;

import com.booking.booking.domain.Booking;
import com.booking.booking.domain.BookingSeat;
import com.booking.booking.domain.BookingStatus;
import com.booking.booking.repository.BookingRepository;
import com.booking.booking.repository.BookingSeatRepository;
import com.booking.seat.domain.SeatLock;
import com.booking.seat.repository.SeatLockRepository;
import com.booking.show.domain.Show;
import com.booking.auth.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final SeatLockRepository seatLockRepository;

    /**
     * STEP A: Create booking AFTER seat lock, BEFORE payment
     */
    @Transactional
    public Booking initiateBooking(Long userId, Long showId) {

        LocalDateTime now = LocalDateTime.now();

        // validate seat locks exist
        List<SeatLock> seatLocks =
                seatLockRepository.findByUser_UserIdAndShow_ShowIdAndExpiresAtAfter(
                        userId, showId, now
                );

        if (seatLocks.isEmpty()) {
            throw new IllegalStateException("Seat lock expired or not found");
        }

        User user = new User();
        user.setUserId(userId);

        Show show = new Show();
        show.setShowId(showId);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setStatus(BookingStatus.INITIATED);
        booking.setBookingTime(now);

        return bookingRepository.save(booking);
    }

    /**
     * STEP B: Confirm booking AFTER payment success
     */
    @Transactional
    public void confirmBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        if (booking.getStatus() == BookingStatus.CONFIRMED) {
            return; // idempotent safety
        }

        LocalDateTime now = LocalDateTime.now();

        List<SeatLock> seatLocks =
                seatLockRepository.findByUser_UserIdAndShow_ShowIdAndExpiresAtAfter(
                        booking.getUser().getUserId(),
                        booking.getShow().getShowId(),
                        now
                );

        if (seatLocks.isEmpty()) {
            booking.setStatus(BookingStatus.EXPIRED);
            bookingRepository.save(booking);
            throw new IllegalStateException("Seat locks expired before confirmation");
        }

        // convert locks → booking seats
        for (SeatLock seatLock : seatLocks) {
            BookingSeat bookingSeat = new BookingSeat();
            bookingSeat.setBooking(booking);
            bookingSeat.setSeat(seatLock.getSeat());
            bookingSeatRepository.save(bookingSeat);
        }

        // delete locks
        seatLockRepository.deleteAll(seatLocks);

        // confirm booking
        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);
    }
}
