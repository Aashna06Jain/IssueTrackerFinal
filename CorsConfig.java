package com.its.apigateway.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// lets the angular app (running on port 4200) call the gateway
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")                          // all urls
                .allowedOrigins("http://localhost:4200")    // only our angular app
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}