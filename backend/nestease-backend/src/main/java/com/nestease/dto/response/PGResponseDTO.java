package com.nestease.dto.response;

import java.math.BigDecimal;

import com.nestease.common.enums.GenderPolicy;
import com.nestease.common.enums.PropertyType;
import com.nestease.common.enums.PGStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PGResponseDTO {

    private Long id;
    private String name;
    private String description;
    private PropertyType propertyType;
    private GenderPolicy genderPolicy;
    private String addressLine;
    private String locality;
    private String city;
    private String state;
    private String postalCode;
    private Double latitude;
    private Double longitude;
    private BigDecimal monthlyRentFrom;
    private PGStatus status;
    private Long ownerId;
}
