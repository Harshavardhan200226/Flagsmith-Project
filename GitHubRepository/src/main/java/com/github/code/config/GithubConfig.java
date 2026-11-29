package com.github.code.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class GithubConfig {

    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
