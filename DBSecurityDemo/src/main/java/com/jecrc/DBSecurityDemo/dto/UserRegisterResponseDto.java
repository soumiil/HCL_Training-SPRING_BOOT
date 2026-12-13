package com.jecrc.DBSecurityDemo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserRegisterResponseDto {
    private String username;
    private String message;
}
