package br.com.fiap3esa.orbitalwatch.infra;

import br.com.fiap3esa.orbitalwatch.domain.alerta.AlertaNotFoundException;
import br.com.fiap3esa.orbitalwatch.domain.satelite.SateliteNotFoundException;
import br.com.fiap3esa.orbitalwatch.domain.sensor.SensorNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class TratadorGlobalErros {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Void> tratarEntityNotFound() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(SateliteNotFoundException.class)
    public ResponseEntity<DadosMessageErro> tratarSateliteNotFound(SateliteNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new DadosMessageErro(e.getMessage()));
    }

    @ExceptionHandler(SensorNotFoundException.class)
    public ResponseEntity<DadosMessageErro> tratarSensorNotFound(SensorNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new DadosMessageErro(e.getMessage()));
    }

    @ExceptionHandler(AlertaNotFoundException.class)
    public ResponseEntity<DadosMessageErro> tratarAlertaNotFound(AlertaNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new DadosMessageErro(e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<DadosBadRequest>> tratarBadRequest(MethodArgumentNotValidException e) {
        List<FieldError> erros = e.getFieldErrors();
        return ResponseEntity.badRequest().body(erros.stream().map(DadosBadRequest::new).toList());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<DadosMessageErro> tratarGenericException(Exception e) {
        return ResponseEntity.unprocessableEntity().body(new DadosMessageErro(e.getMessage()));
    }

    private record DadosBadRequest(String field, String message) {
        public DadosBadRequest(FieldError erro) {
            this(erro.getField(), erro.getDefaultMessage());
        }
    }

    private record DadosMessageErro(String message) {
    }
}
