package si.uni.lj.fri.plantcare.weather.api;

import si.uni.lj.fri.plantcare.weather.services.WeatherService;
import si.uni.lj.fri.plantcare.weather.model.RainForecast;

import jakarta.inject.Inject;

import java.time.LocalDate;
import java.util.Optional;

public class WeatherResource implements WeatherApi {
    
    @Inject 
    WeatherService service;

    @Override
    public RainForecast getRainForecast() {
        Optional<LocalDate> rainyDay = service.getNextRainDate();
        return toDto(rainyDay);
    }


    private static RainForecast toDto(Optional<LocalDate> rainyDay) {
        RainForecast dto = new RainForecast(WeatherService.LOCATION);
        if (!rainyDay.isEmpty()) {
            dto.setNextRainDate(rainyDay.orElseThrow());
        }
        return dto;
    }
}
