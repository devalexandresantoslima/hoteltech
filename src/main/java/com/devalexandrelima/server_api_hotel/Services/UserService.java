package com.devalexandrelima.server_api_hotel.Services;

import com.devalexandrelima.server_api_hotel.DTOs.UserRequestDTO;
import com.devalexandrelima.server_api_hotel.Models.User;
import com.devalexandrelima.server_api_hotel.Repositorys.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public String createNewUser(UserRequestDTO dto) {
        User user = new User();

        user.setFull_name(dto.getFull_name());
        user.setAge(dto.getAge());
        user.setBirthday(dto.getBirthday());
        user.setPassword(dto.getPassword());

        userRepository.save(user);
        return "Usuario Criado com sucesso";
    }
}
