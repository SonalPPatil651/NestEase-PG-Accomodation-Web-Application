package com.nestease.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nestease.entities.Room;
import com.nestease.common.enums.AvailabilityStatus;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByPg_Id(Long pgId);

    List<Room> findByAvailabilityStatus(AvailabilityStatus status);

    Optional<Room> findByPg_IdAndRoomNumber(Long pgId, String roomNumber);
}