package rodrigo.ucsal.dev.rpghub.infra.exception;

import java.time.OffsetDateTime;
import java.util.Map;

public record ApiError(
        String error,
        String message,
        OffsetDateTime timestamp,
        Map<String, Object> details
) {
}
