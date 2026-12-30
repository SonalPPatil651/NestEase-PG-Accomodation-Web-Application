package com.nestease.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nestease.entities.Booking;
import com.nestease.common.enums.BookingStatus;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByTenant_Id(Long tenantId);

    List<Booking> findByPg_Id(Long pgId);

    List<Booking> findByRoom_Id(Long roomId);

    List<Booking> findByStatus(BookingStatus status);
}
