package com.booking.theater.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "theatres")
public class Theater {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "theater_id")
    private Long theaterId;

    @Column(nullable = false,length = 50)
    private String name;

    @Column(nullable = false,length = 15)
    private String city;

    @Column(nullable = false,length = 100)
    private String address;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;


    //Run this method automatically just BEFORE the entity is inserted into the database
    @PrePersist
    private  void onCreate(){
        this.createdAt=LocalDateTime.now();
    }

}
