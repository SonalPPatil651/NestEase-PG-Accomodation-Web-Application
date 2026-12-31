package com.nestease.dto.request;

import java.math.BigDecimal;

import com.nestease.common.enums.GenderPolicy;
import com.nestease.common.enums.PropertyType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PGRequestDTO {

    @NotBlank
    private String name;

    private String description;

    @NotNull
    private PropertyType propertyType;

    @NotNull
    private GenderPolicy genderPolicy;

    @NotBlank
    private String addressLine;

    @NotBlank
    private String locality;

    @NotBlank
    private String city;

    @NotBlank
    private String state;

    @NotBlank
    private String postalCode;

    private Double latitude;
    private Double longitude;

    @PositiveOrZero
    private BigDecimal monthlyRentFrom;

    @NotNull
    private Long ownerId;
}