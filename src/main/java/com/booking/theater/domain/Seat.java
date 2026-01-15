package com.booking.theater.domain;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "seats",
uniqueConstraints = {
        @UniqueConstraint(columnNames = {"screen_id","seat_number"})
})
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="seat_id")
    private Long seatId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="screen_id",nullable = false)
    private Screen screen;

    @Column(name = "seat_number",length = 20,nullable = false)
    private String seatNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "seat_type",nullable = false,length = 20)
    private SeatType seatType;

}
