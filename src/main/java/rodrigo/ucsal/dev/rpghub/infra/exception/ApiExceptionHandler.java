package rodrigo.ucsal.dev.rpghub.infra.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.OffsetDateTime;
import java.util.Map;


@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiError> handleNotFound(NotFoundException ex) {
        ApiError body = new ApiError("NOT_FOUND", ex.getMessage(), OffsetDateTime.now(), Map.of());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiError> handleConflict(ConflictException ex){
        ApiError body = new ApiError("CONFLICT", ex.getMessage(), OffsetDateTime.now(), Map.of());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiError> handleConstraintViolation(ConstraintViolationException ex){
        ApiError body = new ApiError("VALIDATION_ERROR", ex.getMessage(), OffsetDateTime.now(), Map.of());
        return ResponseEntity.badRequest().body(body);
    }

}
