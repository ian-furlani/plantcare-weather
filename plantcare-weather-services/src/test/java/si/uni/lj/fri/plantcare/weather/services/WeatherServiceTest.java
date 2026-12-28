package si.uni.lj.fri.plantcare.weather.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import si.uni.lj.fri.plantcare.weather.services.exceptions.ForecastUnavailableException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class WeatherServiceTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 12, 28);
    private static final LocalDate TOMORROW = LocalDate.of(2026, 12, 29);
    private static final double LATITUDE = WeatherService.LATITUDE;
    private static final double LONGITUDE = WeatherService.LONGITUDE;

    @Mock OpenMeteoClient client;

    @InjectMocks WeatherService service;

    @Test
    void testGetRainForecastToday() {
        when(client.getForecast(LATITUDE, LONGITUDE))
                .thenReturn(
                        new OpenMeteoForecast(
                                new OpenMeteoForecast.Daily(
                                        List.of(TODAY, TOMORROW), List.of(5.0, 0.0))));

        assertEquals(Optional.of(TODAY), service.getNextRainDate());
    }

    @Test
    void testGetRainForecastTomorrow() {
        when(client.getForecast(LATITUDE, LONGITUDE))
                .thenReturn(
                        new OpenMeteoForecast(
                                new OpenMeteoForecast.Daily(
                                        List.of(TODAY, TOMORROW), List.of(0.0, 5.0))));

        assertEquals(Optional.of(TOMORROW), service.getNextRainDate());
    }

    @Test
    void testNoRain() {
        when(client.getForecast(LATITUDE, LONGITUDE))
                .thenReturn(
                        new OpenMeteoForecast(
                                new OpenMeteoForecast.Daily(
                                        List.of(TODAY, TOMORROW), List.of(0.0, 0.9))));

        assertEquals(Optional.empty(), service.getNextRainDate());
    }

    @Test
    void testMissingDaily() {
        when(client.getForecast(LATITUDE, LONGITUDE))
            .thenReturn(new OpenMeteoForecast(null));

        assertThrows(ForecastUnavailableException.class, () -> service.getNextRainDate());
    }

    @Test
    void testInvalidDailyTable() {
        when(client.getForecast(LATITUDE, LONGITUDE))
                .thenReturn(
                        new OpenMeteoForecast(
                                new OpenMeteoForecast.Daily(
                                        List.of(TODAY, TOMORROW), List.of(5.0))));

        assertThrows(ForecastUnavailableException.class, () -> service.getNextRainDate());
    }

    @Test
    void testRequestFails() {
        when(client.getForecast(LATITUDE, LONGITUDE))
                .thenThrow(new RuntimeException("request failed"));

        assertThrows(ForecastUnavailableException.class, () -> service.getNextRainDate());
    }
}
