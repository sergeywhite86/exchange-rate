package org.sergey_white.exchangerateapp.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;

@Configuration
public class WebClientConfig {

    @Value("${app.cbr.xml-api-url:https://www.cbr.ru}")
    private String cbrApiUrl;

    @Bean
    public WebClient webClient() {
        HttpClient httpClient = HttpClient.create()
                .responseTimeout(Duration.ofSeconds(10));

        return WebClient.builder()
                .baseUrl(cbrApiUrl)
                .defaultHeader("Accept", MediaType.APPLICATION_XML_VALUE)
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();
    }
}