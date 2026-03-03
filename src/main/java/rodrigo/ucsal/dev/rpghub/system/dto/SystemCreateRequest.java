package rodrigo.ucsal.dev.rpghub.system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SystemCreateRequest(
        @NotBlank
        @Size(max = 255)
        String name,

        @Size(max = 300)
        String description
) {
}
