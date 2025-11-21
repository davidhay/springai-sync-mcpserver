package com.ealanta.mcpserv;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.wiremock.spring.EnableWireMock;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(
        classes = WeatherServiceTest.TestConfig.class, 
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = {"weather.api.base-url=http://localhost:${wiremock.server.port}"})
@EnableWireMock
class WeatherServiceTest {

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
        // Stub the response for the points endpoint
        stubFor(get(urlEqualTo("/points/33.749,-84.388"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/geo+json")
                        .withBody("""
                                {
                                    "properties": {
                                        "forecast": "%s/gridpoints/FFC/51,89/forecast"
                                    }
                                }
                                """.formatted(weatherApiBaseURL))));

        // Stub the response for the forecast endpoint
        stubFor(get(urlEqualTo("/gridpoints/FFC/51,89/forecast"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/geo+json")
                        .withBody("""
                                {
                                    "properties": {
                                        "periods": [
                                            {
                                                "name": "This Afternoon",
                                                "temperature": 75,
                                                "temperatureUnit": "F",
                                                "windSpeed": "5 to 10 mph",
                                                "windDirection": "SW",
                                                "detailedForecast": "Sunny, with a high near 75. Southwest wind 5 to 10 mph."
                                            }
                                        ]
                                    }
                                }
                                """)));

        // Call the service method
        String result = weatherService.getWeatherForecastByLocation(33.7490, -84.3880);

        // Assert the result
        assertTrue(result.contains("This Afternoon:"));
        assertTrue(result.contains("Temperature: 75 F"));
        assertTrue(result.contains("Wind: 5 to 10 mph SW"));
        assertTrue(result.contains("Forecast: Sunny, with a high near 75. Southwest wind 5 to 10 mph."));
    }

    @TestConfiguration
    static class TestConfig {}
}