package com.movierater

import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestParam

@FeignClient(name = "ImdbClient", url = "https://api.imdbapi.dev")
interface ImdbClient {

    @GetMapping("/search/titles")
    fun searchMovies(
        @RequestParam(value = "query") query: String,
        @RequestParam(value = "limit") limit: Int
    ):ImdbSearchResponse


    @GetMapping("/titles/{imdbId}")
    fun getMovieById(
        @PathVariable(value = "imdbId") imdbId: String
    ): ImdbTitleResponse



}