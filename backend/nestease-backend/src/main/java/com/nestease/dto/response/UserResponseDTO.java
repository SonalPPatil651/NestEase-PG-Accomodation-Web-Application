package com.nestease.dto.response;

import com.nestease.common.enums.Role;
import com.nestease.common.enums.AccountStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Role role;
    private AccountStatus accountStatus;
}
