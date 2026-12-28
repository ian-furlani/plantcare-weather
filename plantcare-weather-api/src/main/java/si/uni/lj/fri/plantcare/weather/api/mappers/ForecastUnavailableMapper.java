package si.uni.lj.fri.plantcare.weather.api.mappers;

import si.uni.lj.fri.plantcare.weather.services.exceptions.ForecastUnavailableException;
import si.uni.lj.fri.plantcare.weather.model.Problem;

import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.core.Response;

import org.jboss.logging.Logger;

@Provider
public class ForecastUnavailableMapper implements ExceptionMapper<ForecastUnavailableException> {

    private static final Logger LOG = Logger.getLogger(ForecastUnavailableMapper.class);

    @Override
    public Response toResponse(ForecastUnavailableException exception) {
        LOG.error("Weather forecast unavailable", exception);
        
        Response.Status status = Response.Status.BAD_GATEWAY;
        return Response
            .status(status)
            .type("application/problem+json")
            .entity(new Problem(status.getStatusCode(), "Weather forecast unavailable"))
            .build();
    }
}
