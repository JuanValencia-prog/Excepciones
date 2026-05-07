package co.edu.cesde.excepcion;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EdadInvalidaException.class)
    public ResponseEntity<Map<String, Object>> manejarEdadInvalida(EdadInvalidaException ex) {
        Map<String, Object> cuerpo = Map.of(
                "timestamp",    LocalDateTime.now().toString(),
                "status",       400,
                "error",        "Edad invalida",
                "mensaje",      ex.getMessage(),
                "codigoError",  ex.getCodigoError
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(cuerpo);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> manejarNulo(NullPointerException ex) {
        Map<String, Object> cuerpo = Map.of(
                "timestamp", LocalDateTime.now().toString(),
                "status", 400,
                "error", "Valor nulo",
                "mensaje", ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(cuerpo);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> manejarGenerico(Exception ex) {
        Map<String, Object> cuerpo = Map.of(
                "timestamp", LocalDateTime.now().toString(),
                "status", 500,
                "error", "Error Interno",
                "mensaje", ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(cuerpo);
    }
}