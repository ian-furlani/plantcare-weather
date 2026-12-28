package si.uni.lj.fri.plantcare.weather.services;

import si.uni.lj.fri.plantcare.weather.services.exceptions.ForecastUnavailableException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class WeatherService {

    public static final String LOCATION = "Ljubljana";
    public static final double LATITUDE = 46.05;
    public static final double LONGITUDE = 14.51;

    private static final double MIN_RAIN_MM = 1.0;

    @Inject @RestClient OpenMeteoClient client;

    public Optional<LocalDate> getNextRainDate() {
        OpenMeteoForecast forecast;
        try {
            forecast = client.getForecast(LATITUDE, LONGITUDE);
        } catch (Exception e) {
            throw new ForecastUnavailableException("Open-Meteo request failed", e);
        }

        if (forecast == null || forecast.daily() == null) {
            throw new ForecastUnavailableException("Open-Meteo data missing");
        }

        List<LocalDate> days = forecast.daily().time();
        List<Double> precipitationSums = forecast.daily().precipitationSum();

        if (days == null
                || days.size() == 0
                || precipitationSums == null
                || precipitationSums.size() == 0
                || days.size() != precipitationSums.size()) {
            throw new ForecastUnavailableException("Open-Meteo returned unusable data");
        }

        for (int i = 0; i < days.size(); i++) {
            if (precipitationSums.get(i) != null && precipitationSums.get(i) >= MIN_RAIN_MM) {
                return Optional.of(days.get(i));
            }
        }
        return Optional.empty();
    }
}
