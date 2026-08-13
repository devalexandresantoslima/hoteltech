package com.devalexandrelima.server_api_hotel.Controllers;

import com.devalexandrelima.server_api_hotel.DTOs.UserRequestDTO;
import com.devalexandrelima.server_api_hotel.Models.User;
import com.devalexandrelima.server_api_hotel.Services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createNewUser(@RequestBody UserRequestDTO dto) {
        return userService.createNewUser(dto);
    }
}
