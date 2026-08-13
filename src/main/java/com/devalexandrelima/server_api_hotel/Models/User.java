package com.devalexandrelima.server_api_hotel.Models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class User {
    private Integer id;
    private String full_name;
    private Integer age;
    private String birthday;
    private String password; // Trocar para Hash!
}
