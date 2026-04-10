package com.desarrollo.Movie_Taller.services;

import com.desarrollo.Movie_Taller.models.User;
import com.desarrollo.Movie_Taller.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void save(User user) {
        user.setContraseña(passwordEncoder.encode(user.getContraseña()));
        userRepository.save(user);
    }
}