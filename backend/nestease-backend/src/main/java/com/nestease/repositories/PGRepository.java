package com.nestease.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nestease.entities.PG;
import com.nestease.common.enums.PGStatus;

@Repository
public interface PGRepository extends JpaRepository<PG, Long> {

    List<PG> findByOwner_Id(Long ownerId);

    List<PG> findByCityIgnoreCase(String city);

    List<PG> findByStatus(PGStatus status);
}