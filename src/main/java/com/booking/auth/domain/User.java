package com.booking.auth.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;



@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(nullable = false,length = 50)
    private String name;

    @Column(nullable = false,length = 50,unique = true)
    private String email;

    @Column(nullable = false,length = 12)
    private String phone;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;


    @PrePersist
    private  void onCreate(){
        this.createdAt=LocalDateTime.now();
    }

}
