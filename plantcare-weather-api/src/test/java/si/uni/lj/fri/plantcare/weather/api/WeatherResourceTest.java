package si.uni.lj.fri.plantcare.weather.api;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.response.Response;

import org.junit.jupiter.api.Test;

import si.uni.lj.fri.plantcare.weather.services.WeatherService;
import si.uni.lj.fri.plantcare.weather.services.exceptions.ForecastUnavailableException;

import java.time.LocalDate;
import java.util.Optional;

@QuarkusTest
public class WeatherResourceTest {

    private static final String PATH = "/v1/weather/forecast/next-rain";

    @InjectMock WeatherService service;

    @Test
    void returnsDateFromGetRainForecast() {
        when(service.getNextRainDate()).thenReturn(Optional.of(LocalDate.of(2026, 12, 28)));

        Response response = given().get(PATH);
        assertEquals(200, response.statusCode());
        assertEquals("Ljubljana", response.jsonPath().getString("location"));
        assertEquals("2026-12-28", response.jsonPath().getString("nextRainDate"));
    }

    @Test
    void returnsNoDateWhenGetRainForecast() {
        when(service.getNextRainDate()).thenReturn(Optional.empty());

        Response response = given().get(PATH);
        assertEquals(200, response.statusCode());
        assertEquals("Ljubljana", response.jsonPath().getString("location"));
        assertNull(response.jsonPath().getString("nextRainDate"));
    }

    @Test
    void returnsBadGatewayWhenForecastIsUnavailable() {
        when(service.getNextRainDate())
            .thenThrow(new ForecastUnavailableException("test"));

        Response response = given().get(PATH);
        assertEquals(502, response.statusCode());
        assertEquals("application/problem+json", response.contentType());
        assertEquals(502, response.jsonPath().getInt("status"));
        assertEquals("Weather forecast unavailable", response.jsonPath().getString("title"));
    }
}
