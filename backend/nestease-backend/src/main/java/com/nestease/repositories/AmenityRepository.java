package com.nestease.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nestease.entities.Amenity;
import com.nestease.common.enums.AmenityCategory;

@Repository
public interface AmenityRepository extends JpaRepository<Amenity, Long> {

    Optional<Amenity> findByNameIgnoreCase(String name);

    List<Amenity> findByCategory(AmenityCategory category);

    List<Amenity> findByActiveTrue();
}