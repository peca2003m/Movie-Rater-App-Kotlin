package com.movierater.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "review")
class ReviewEntity {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    var user: UserEntity? = null

    @ManyToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id")
    var movie: MovieEntity? = null

    @Column(name = "rating")
    var rating: Int? = null

    @Column(name = "review")
    var reviewText: String = ""

    @Column(name = "created_at")
    var createdAt: LocalDateTime = LocalDateTime.now()
}