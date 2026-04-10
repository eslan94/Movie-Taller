package com.desarrollo.Movie_Taller.controllers;

import com.desarrollo.Movie_Taller.models.User;
import com.desarrollo.Movie_Taller.repository.UserRepository;
import com.desarrollo.Movie_Taller.services.MoviesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private MoviesService moviesService;

    @Autowired
    private UserRepository userRepository; // Necesitamos esto para buscar el nombre

    @GetMapping({"/", "/home"})
    public String index(Model model, Authentication authentication) {
        if (authentication != null) {
            
            String email = authentication.getName();
            User user = userRepository.findByEmail(email);

            if (user != null) {
                model.addAttribute("username", user.getNombre()); // Pasamos el nombre real


                boolean isAdmin = authentication.getAuthorities().stream()
                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
                model.addAttribute("isAdmin", isAdmin);
            }
        }

        model.addAttribute("movies", moviesService.findAll());
        return "movies/home";
    }
}