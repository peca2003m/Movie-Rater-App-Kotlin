package com.movierater.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "movie")
class MovieEntity {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null

    @Column(name = "image_url")
    var imageUrl: String = ""

    @Column(name = "title")
    var title: String = ""

    @Column(name = "imdb_id")
    var imdbId: String = ""

    @Column(name = "description")
    var description: String = ""

    @Column(name = "movie_year")
    var year: Int? = null
}