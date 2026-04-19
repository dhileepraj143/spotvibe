package com.dileep.smartrecommenderbackend;

import lombok.Data;

@Data
public class PlaceResponse {
    private Long id;
    private String name;
    private String address;
    private String category;
    private Double rating;
    private String openHours;
    private String specialFeature;
    private String priceRange;
    private Double distanceKm;

    public PlaceResponse(Place place, double distanceKm) {
        this.id = place.getId();
        this.name = place.getName();
        this.address = place.getAddress();
        this.category = place.getCategory();
        this.rating = place.getRating();
        this.openHours = place.getOpenHours();
        this.specialFeature = place.getSpecialFeature();
        this.priceRange = place.getPriceRange();
        this.distanceKm = Math.round(distanceKm * 100.0) / 100.0; // round to 2 decimal
    }
}
