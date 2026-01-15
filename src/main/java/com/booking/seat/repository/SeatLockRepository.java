package com.booking.seat.repository;

import com.booking.seat.domain.SeatLock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SeatLockRepository extends JpaRepository<SeatLock, Long> {

    boolean existsByShow_ShowIdAndSeat_SeatId(Long showId, Long seatId);

    List<SeatLock> findByExpiresAtBefore(LocalDateTime time);
    List<SeatLock> findByShow_ShowIdAndExpiresAtAfter(Long showId, LocalDateTime time);
    void deleteByShow_ShowIdAndSeat_SeatId(Long showId, Long seatId);

    List<SeatLock> findByUser_UserIdAndShow_ShowIdAndExpiresAtAfter(
            Long userId,
            Long showId,
            LocalDateTime now
    );

}
