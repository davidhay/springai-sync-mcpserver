package com.ealanta.mcpserv;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class WeatherServiceIT {

    @Value("${weather.api.base-url}")
    String weatherApiBaseURL;
    
    @Autowired
    private WeatherService weatherService;

    @BeforeEach
    void setup() {
        System.out.println("Weather API Base URL: " + weatherApiBaseURL);
    }
    
    @Test
    void getWeatherForecastByLocation_forAtlanta() {
        // Call the service method
        String result = weatherService.getWeatherForecastByLocation(33.7490, -84.3880);

        System.out.println(result);
    }

}