package com.desarrollo.Movie_Taller.controllers;

import com.desarrollo.Movie_Taller.models.Movies;
import com.desarrollo.Movie_Taller.services.MoviesService;
import com.desarrollo.Movie_Taller.services.GenreService;
import com.desarrollo.Movie_Taller.services.ClassificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/movies")
public class MovieController {

    @Autowired
    private MoviesService moviesService;
    @Autowired
    private GenreService genreService;
    @Autowired
    private ClassificationService classificationService;

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("movie", new Movies());
        model.addAttribute("genres", genreService.findAll());
        model.addAttribute("classifications", classificationService.findAll());
        return "movies/addMovie";
    }

    @PostMapping("/save")
    public String saveMovie(@ModelAttribute("movie") Movies movie) {
        moviesService.save(movie);
        return "redirect:/home";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("movie", moviesService.findById(id));
        model.addAttribute("genres", genreService.findAll());
        model.addAttribute("classifications", classificationService.findAll());
        return "movies/addMovie";
    }

    @PostMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        moviesService.deleteById(id);
        return "redirect:/home";
    }
}