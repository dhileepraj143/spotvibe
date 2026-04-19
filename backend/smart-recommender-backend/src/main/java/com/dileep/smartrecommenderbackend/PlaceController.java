package com.dileep.smartrecommenderbackend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/places")
@CrossOrigin(origins = "*")
public class PlaceController {

    @Autowired
    private PlaceRepository placeRepository;

    @GetMapping("/hello")
    public String hello() {
        return "✅ Hello from SpotVibe Backend!";
    }

    @GetMapping("/recommend")
    public List<PlaceResponse> recommendPlaces(
            @RequestParam Double lat,
            @RequestParam Double lon,
            @RequestParam String mood,
            @RequestParam(defaultValue = "15") Double maxDistanceKm,
            @RequestParam(defaultValue = "distance") String sortBy) {

        List<Place> allPlaces = placeRepository.findAll();

        return allPlaces.stream()
                .filter(place -> isMatchingMood(place.getMoodTags(), mood.toLowerCase()))
                .map(place -> {
                    double distance = calculateHaversineDistance(lat, lon,
                            place.getLatitude(), place.getLongitude());
                    return new PlaceResponse(place, distance);
                })
                .filter(response -> response.getDistanceKm() <= maxDistanceKm)
                .sorted((a, b) -> {
                    if (sortBy.equalsIgnoreCase("rating")) {
                        // Highest Rated First
                        if (Double.compare(b.getRating(), a.getRating()) != 0) {
                            return Double.compare(b.getRating(), a.getRating());
                        }
                        return Double.compare(a.getDistanceKm(), b.getDistanceKm());
                    } else {
                        // Nearest First (Default)
                        if (Double.compare(a.getDistanceKm(), b.getDistanceKm()) != 0) {
                            return Double.compare(a.getDistanceKm(), b.getDistanceKm());
                        }
                        return Double.compare(b.getRating(), a.getRating());
                    }
                })
                .limit(12)
                .collect(Collectors.toList());
    }

    // Mood Matching Logic
    private boolean isMatchingMood(String moodTags, String userMood) {
        if (moodTags == null || moodTags.isEmpty()) return false;
        String tags = moodTags.toLowerCase();

        return switch (userMood) {
            case "work" -> tags.contains("work") || tags.contains("quiet");
            case "date" -> tags.contains("date") || tags.contains("romantic");
            case "quickbite" -> tags.contains("quickbite");
            case "budget" -> tags.contains("budget") || tags.contains("low") || tags.contains("cheap");
            default -> true;
        };
    }

    // Haversine Distance Formula
    private double calculateHaversineDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Earth radius in km
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}