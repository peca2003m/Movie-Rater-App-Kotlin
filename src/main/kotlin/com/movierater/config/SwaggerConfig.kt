package com.movierater.config

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.security.SecurityRequirement
import io.swagger.v3.oas.models.security.SecurityScheme
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SwaggerConfig {

    @Bean
    fun customSwagger(): OpenAPI = OpenAPI()
        .info(Info()
            .title("Movie Rater App")
            .version("1.0")
            .description("App for rating movies"))
        .addSecurityItem(SecurityRequirement().addList("basicAuth"))
        .components(Components().addSecuritySchemes("basicAuth",
            SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("basic")))
}