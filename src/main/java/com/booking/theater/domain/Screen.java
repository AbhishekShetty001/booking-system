package com.booking.theater.domain;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Getter
@Setter
@Table(name = "screens")
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "screen_id")
    //JPA uses null identifiers to detect new entities.
    //Using wrapper types like Long allows this lifecycle detection, whereas primitives default to 0 and can cause incorrect persistence behavior
    private Long screenId;


    //FetchType.LAZY to avoid unnecessary data loading and control when relationships are fetched.
    //This improves performance and prevents accidental N+1 queries.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="theater_id",nullable = false)
    private Theater theater;

    @Column(name = "screen_name",length = 25,nullable = false)
    private String screenName;

    @Column(name="total_seats")
    private Integer totalSeats;


}
