package com.nestease.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nestease.entities.Complaint;
import com.nestease.common.enums.ComplaintStatus;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findByUser_Id(Long userId);

    List<Complaint> findByPg_Id(Long pgId);

    List<Complaint> findByBooking_Id(Long bookingId);

    List<Complaint> findByStatus(ComplaintStatus status);
}