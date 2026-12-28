package si.uni.lj.fri.plantcare.weather.services.exceptions;

public class ForecastUnavailableException extends RuntimeException {

    public ForecastUnavailableException(String msg) {
        super(msg);
    }

    public ForecastUnavailableException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
