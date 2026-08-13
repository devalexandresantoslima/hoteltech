package com.devalexandrelima.server_api_hotel.DTOs;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class UserRequestDTO {
    private String full_name;
    private Integer age;
    private String birthday;
    private String password; // Trocar para Hash!
}
