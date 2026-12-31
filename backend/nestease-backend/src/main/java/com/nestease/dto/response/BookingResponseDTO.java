package com.nestease.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.nestease.common.enums.BookingStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingResponseDTO {

    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private BookingStatus status;
    private BigDecimal totalAmount;
    private Long tenantId;
    private Long pgId;
    private Long roomId;
    private LocalDateTime requestedAt;
    private LocalDateTime confirmedAt;
    private LocalDateTime cancelledAt;
}