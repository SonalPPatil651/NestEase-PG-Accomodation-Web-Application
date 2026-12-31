package com.nestease.dto.response;

import java.math.BigDecimal;

import com.nestease.common.enums.RoomType;
import com.nestease.common.enums.AvailabilityStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomResponseDTO {

    private Long id;
    private String roomNumber;
    private RoomType roomType;
    private Integer capacity;
    private BigDecimal rent;
    private BigDecimal deposit;
    private AvailabilityStatus availabilityStatus;
    private String description;
    private Long pgId;
}
