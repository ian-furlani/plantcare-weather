package si.uni.lj.fri.plantcare.weather.services;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OpenMeteoForecast(Daily daily) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Daily(
            List<LocalDate> time,
            @JsonProperty("precipitation_sum") List<Double> precipitationSum) { }
}
