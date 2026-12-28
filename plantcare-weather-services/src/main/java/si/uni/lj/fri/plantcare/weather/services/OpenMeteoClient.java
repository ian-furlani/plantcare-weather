package si.uni.lj.fri.plantcare.weather.services;

import io.quarkus.rest.client.reactive.ClientQueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@RegisterRestClient(configKey = "open-meteo")
@ClientQueryParam(name = "daily", value="precipitation_sum")
@ClientQueryParam(name = "forecast_days", value = "7")
@ClientQueryParam(name = "timezone", value = "Europe/Ljubljana")
@Path("/v1/forecast")
public interface OpenMeteoClient {
    @GET
    OpenMeteoForecast getForecast(@QueryParam("latitude") double latitude,
                                  @QueryParam("longitude") double longitude);
}
