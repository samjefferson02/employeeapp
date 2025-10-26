package com.microservices.employeeapp.config;



import feign.auth.BasicAuthRequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig
{
    @Bean
    public BasicAuthRequestInterceptor basicAuthRequestInterceptor() {
        // Provide username and password of Department service
        return new BasicAuthRequestInterceptor("sam", "1234");
    }
}
