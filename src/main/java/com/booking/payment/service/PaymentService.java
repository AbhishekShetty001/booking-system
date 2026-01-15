package com.booking.payment.service;

import com.booking.booking.domain.Booking;
import com.booking.booking.service.BookingService;
import com.booking.payment.domain.Payment;
import com.booking.payment.domain.PaymentStatus;
import com.booking.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingService bookingService;

    /**
     * STEP 1: Create payment intent
     */
    @Transactional
    public Payment createPaymentIntent(Booking booking) {

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(BigDecimal.valueOf(booking.getTotalAmount())); // or passed in
        payment.setStatus(PaymentStatus.PENDING);
        payment.setTransactionRef(UUID.randomUUID().toString());

        return paymentRepository.save(payment);
    }

    /**
     * STEP 2: Confirm payment (called by gateway callback)
     */
    @Transactional
    public void confirmPayment(String transactionRef) {

        Payment payment = paymentRepository.findByTransactionRef(transactionRef)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            return; // idempotency
        }

        payment.setStatus(PaymentStatus.SUCCESS);
        paymentRepository.save(payment);

        // TRIGGER BOOKING CONFIRMATION
        bookingService.confirmBooking(payment.getBooking().getBookingId());
    }

    /**
     * STEP 3: Fail payment
     */
    @Transactional
    public void failPayment(String transactionRef) {

        Payment payment = paymentRepository.findByTransactionRef(transactionRef)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.FAILED) {
            return;
        }

        payment.setStatus(PaymentStatus.FAILED);
        paymentRepository.save(payment);
    }
}
