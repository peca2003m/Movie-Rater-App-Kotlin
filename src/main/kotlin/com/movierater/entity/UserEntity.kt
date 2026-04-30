package com.movierater.entity

import jakarta.persistence.*

@Entity
@Table(name = "\"user\"")
class UserEntity(
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @Column(name = "first_name")
    var firstName: String = "",

    @Column(name = "last_name")
    var lastName: String = "",

    @Column(name = "username")
    var username: String = "",

    @Column(name = "password")
    var password: String = ""
)