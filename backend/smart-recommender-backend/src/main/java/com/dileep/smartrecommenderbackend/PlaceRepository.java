package com.dileep.smartrecommenderbackend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface PlaceRepository extends JpaRepository<Place, Long> {
}
