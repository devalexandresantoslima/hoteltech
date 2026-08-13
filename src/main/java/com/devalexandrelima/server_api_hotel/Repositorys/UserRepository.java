package com.devalexandrelima.server_api_hotel.Repositorys;

import org.springframework.data.jpa.repository.JpaRepository;
import com.devalexandrelima.server_api_hotel.Models.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}
