package sv.edu.uca.plantillabase1.common.utils;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import sv.edu.uca.plantillabase1.domain.dto.response.GeneralResponse;

/**
 * Utilidad para no repetir el armado de respuestas exitosas en cada controller.
 */
@Component
public class ResponseBuilder {

    public ResponseEntity<GeneralResponse> buildResponse(
            String uri,
            String message,
            HttpStatus status,
            Object data
    ) {
        GeneralResponse response = GeneralResponse.builder()
                .uri(uri)
                .message(message)
                .status(status.value())
                .time(LocalDateTime.now())
                .data(data)
                .build();

        return ResponseEntity.status(status).body(response);
    }
}
