package com.movierater.controller

import com.movierater.service.MovieService
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

const val MOVIE_PAGE = "movie_page"

@Controller
class ThymeleafController(

    private val movieService: MovieService

) {

    @GetMapping("/titles/{imdbId}")
    fun showMoviePage(model: Model, @PathVariable("imdbId") imdbId: String): String{
        movieService.customizeMoviePage(model, imdbId);
        return MOVIE_PAGE;
    }

}