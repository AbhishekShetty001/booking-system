package com.booking.seat.service;

import com.booking.auth.domain.User;
import com.booking.booking.domain.Booking;
import com.booking.booking.domain.BookingSeat;
import com.booking.booking.domain.BookingStatus;
import com.booking.booking.repository.BookingRepository;
import com.booking.booking.repository.BookingSeatRepository;
import com.booking.seat.domain.SeatLock;
import com.booking.seat.repository.SeatLockRepository;
import com.booking.show.domain.Show;
import com.booking.show.repository.ShowRepository;
import com.booking.theater.domain.Screen;
import com.booking.theater.domain.Seat;
import com.booking.theater.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final SeatLockRepository seatLockRepository;

    // PUBLIC API (clean and readable)
    public List<Seat> getAllAvailableSeats(Long showId) {

        Screen screen = getScreenForShow(showId);
        List<Seat> allSeats = getAllSeatsForScreen(screen);

        Set<Long> bookedSeatIds = getBookedSeatIds(showId);
        Set<Long> lockedSeatIds = getLockedSeatIds(showId);

        Set<Long> unavailableSeatIds = new HashSet<>();
        unavailableSeatIds.addAll(bookedSeatIds);
        unavailableSeatIds.addAll(lockedSeatIds);

        return subtractUnavailableSeats(allSeats, unavailableSeatIds);
    }


    @Transactional
    public void lockSeats(Long userId, Long showId, List<Long> seatIds) {

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiry = now.plusMinutes(5);



        for (Long seatId : seatIds) {

            User user = new User();
            user.setUserId(userId);

            Show show = new Show();
            show.setShowId(showId);

            Seat seat = new Seat();
            seat.setSeatId(seatId);

            SeatLock lock = new SeatLock();
            lock.setUser(user);
            lock.setShow(show);
            lock.setSeat(seat);
            lock.setLockedAt(now);
            lock.setExpiresAt(expiry);

            seatLockRepository.save(lock);

        }
    }


    // ---------- PRIVATE HELPERS ----------

    private Screen getScreenForShow(Long showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new IllegalArgumentException("Show not found"));
        return show.getScreen();
    }

    private List<Seat> getAllSeatsForScreen(Screen screen) {
        return seatRepository.findByScreen_ScreenId(screen.getScreenId());
    }

    private Set<Long> getBookedSeatIds(Long showId) {

        List<Booking> confirmedBookings =
                bookingRepository.findByShow_ShowIdAndStatus(showId, BookingStatus.CONFIRMED);

        if (confirmedBookings.isEmpty()) {
            return Set.of();
        }

        List<Long> bookingIds = confirmedBookings.stream()
                .map(Booking::getBookingId)
                .toList();

        List<BookingSeat> bookingSeats =
                bookingSeatRepository.findByBooking_BookingIdIn(bookingIds);

        Set<Long> bookedSeatIds = new HashSet<>();
        bookingSeats.forEach(bs ->
                bookedSeatIds.add(bs.getSeat().getSeatId())
        );

        return bookedSeatIds;
    }

    private Set<Long> getLockedSeatIds(Long showId) {

        LocalDateTime now = LocalDateTime.now();

        List<SeatLock> activeLocks =
                seatLockRepository.findByShow_ShowIdAndExpiresAtAfter(showId, now);

        Set<Long> lockedSeatIds = new HashSet<>();
        activeLocks.forEach(lock ->
                lockedSeatIds.add(lock.getSeat().getSeatId())
        );

        return lockedSeatIds;
    }

    private List<Seat> subtractUnavailableSeats(
            List<Seat> allSeats,
            Set<Long> unavailableSeatIds
    ) {
        return allSeats.stream()
                .filter(seat -> !unavailableSeatIds.contains(seat.getSeatId()))
                .toList();
    }



}
