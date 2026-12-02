package br.com.fbiwanted.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient fbiRestClient(RestClient.Builder builder) {
        return builder
                .baseUrl("https://api.fbi.gov")
                .defaultHeader("User-Agent", "FBI-Wanted-Mobile/1.0")
                .build();
    }
}
