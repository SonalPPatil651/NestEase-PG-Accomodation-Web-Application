package com.nestease.dto.request;

import java.math.BigDecimal;

import com.nestease.common.enums.RoomType;
import com.nestease.common.enums.AvailabilityStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomRequestDTO {

    @NotBlank
    private String roomNumber;

    @NotNull
    private RoomType roomType;

    @NotNull
    @Positive
    private Integer capacity;

    @NotNull
    @PositiveOrZero
    private BigDecimal rent;

    @NotNull
    @PositiveOrZero
    private BigDecimal deposit;

    private AvailabilityStatus availabilityStatus;

    private String description;

    @NotNull
    private Long pgId;
}

