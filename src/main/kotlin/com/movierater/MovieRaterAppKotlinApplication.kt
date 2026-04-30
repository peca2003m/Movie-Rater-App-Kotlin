package com.movierater

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@EnableFeignClients
@SpringBootApplication
class MovieRaterAppKotlinApplication

fun main(args: Array<String>) {
	runApplication<MovieRaterAppKotlinApplication>(*args)
}
