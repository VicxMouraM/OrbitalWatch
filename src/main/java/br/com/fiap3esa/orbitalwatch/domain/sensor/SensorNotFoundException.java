package br.com.fiap3esa.orbitalwatch.domain.sensor;

public class SensorNotFoundException extends RuntimeException {
    public SensorNotFoundException(String message) {
        super(message);
    }
}
