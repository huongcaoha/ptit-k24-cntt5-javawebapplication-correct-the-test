package org.example.artworkmanagement.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "artworks")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Artwork {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
    private String title;
    private String artist ;
    private LocalDate date ;
}
