package com.desarrollo.Movie_Taller.controllers;

import com.desarrollo.Movie_Taller.services.MoviesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.stream.Collectors;

@Controller
public class HomeController {

    @Autowired
    private MoviesService moviesService;

    @GetMapping({"/", "/home"})
    public String index(Model model, Authentication authentication) {
        if (authentication != null) {
            String role = authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.joining(","));
            model.addAttribute("role", role);
        }
        model.addAttribute("movies", moviesService.findAll());
        return "movies/home";
    }
}