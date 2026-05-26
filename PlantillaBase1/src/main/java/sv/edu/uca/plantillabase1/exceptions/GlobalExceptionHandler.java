package sv.edu.uca.plantillabase1.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import sv.edu.uca.plantillabase1.domain.dto.response.ApiErrorResponse;

/**
 * Manejo centralizado de errores.
 *
 * Asi los controllers se mantienen limpios y las respuestas de error son
 * consistentes en toda la API.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleResourceNotFoundException(
            ResourceNotFoundException exception,
            HttpServletRequest request
    ) {
        return buildErrorResponse(
                request.getRequestURI(),
                exception.getMessage(),
                HttpStatus.NOT_FOUND,
                List.of(exception.getMessage())
        );
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<ApiErrorResponse> handleBusinessRuleException(
            BusinessRuleException exception,
            HttpServletRequest request
    ) {
        return buildErrorResponse(
                request.getRequestURI(),
                exception.getMessage(),
                HttpStatus.CONFLICT,
                List.of(exception.getMessage())
        );
    }

    @ExceptionHandler(UnprocessableBusinessRuleException.class)
    public ResponseEntity<ApiErrorResponse> handleUnprocessableBusinessRuleException(
            UnprocessableBusinessRuleException exception,
            HttpServletRequest request
    ) {
        return buildErrorResponse(
                request.getRequestURI(),
                exception.getMessage(),
                HttpStatus.UNPROCESSABLE_ENTITY,
                List.of(exception.getMessage())
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {
        List<String> errors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .toList();

        return buildErrorResponse(
                request.getRequestURI(),
                "Validation failed",
                HttpStatus.BAD_REQUEST,
                errors
        );
    }

    @ExceptionHandler({
            MethodArgumentTypeMismatchException.class,
            MissingServletRequestParameterException.class,
            HttpMessageNotReadableException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity<ApiErrorResponse> handleBadRequestException(
            Exception exception,
            HttpServletRequest request
    ) {
        return buildErrorResponse(
                request.getRequestURI(),
                "Invalid request",
                HttpStatus.BAD_REQUEST,
                List.of(exception.getMessage())
        );
    }

    private ResponseEntity<ApiErrorResponse> buildErrorResponse(
            String uri,
            String message,
            HttpStatus status,
            List<String> errors
    ) {
        ApiErrorResponse response = ApiErrorResponse.builder()
                .uri(uri)
                .message(message)
                .status(status.value())
                .time(LocalDateTime.now())
                .errors(errors)
                .build();

        return ResponseEntity.status(status).body(response);
    }
}
