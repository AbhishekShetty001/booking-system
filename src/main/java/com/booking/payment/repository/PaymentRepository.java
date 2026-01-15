package com.booking.payment.repository;

import com.booking.payment.domain.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByBooking_BookingId(Long bookingId);

    Optional<Payment> findByTransactionRef(String transactionRef);
}
