package com.dileep.smartrecommenderbackend;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "places")
@Data  // This generates getters, setters, toString automatically (thanks to Lombok)

public class Place {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String moodTags;        // e.g. "work,quiet,wifi,date"

    private String category;        // cafe, restaurant, etc.

    private Double latitude;
    private Double longitude;

    private String address;

    private Double rating;          // e.g. 4.5

    private String openHours;

    @Column(length = 500)
    private String specialFeature;

    private String priceRange;      // low, medium, high

    // No-arg constructor (required by JPA)
    public Place() {}
}
