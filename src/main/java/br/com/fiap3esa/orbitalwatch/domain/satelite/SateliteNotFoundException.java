package br.com.fiap3esa.orbitalwatch.domain.satelite;

public class SateliteNotFoundException extends RuntimeException {
    public SateliteNotFoundException(String message) {
        super(message);
    }
}
