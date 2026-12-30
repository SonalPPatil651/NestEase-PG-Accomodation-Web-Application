package com.nestease.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nestease.entities.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByUser_Id(Long userId);

    List<Review> findByPg_Id(Long pgId);

    List<Review> findByBooking_Id(Long bookingId);

    boolean existsByBooking_Id(Long bookingId);
}