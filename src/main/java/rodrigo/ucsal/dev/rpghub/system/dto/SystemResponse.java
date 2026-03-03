package rodrigo.ucsal.dev.rpghub.system.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record SystemResponse(
        UUID id,
        String name,
        String description,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {
}
