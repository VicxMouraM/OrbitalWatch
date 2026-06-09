package br.com.fiap3esa.orbitalwatch.domain.alerta;

public class AlertaNotFoundException extends RuntimeException {
    public AlertaNotFoundException(String message) {
        super(message);
    }
}
