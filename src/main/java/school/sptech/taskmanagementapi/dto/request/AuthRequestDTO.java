package school.sptech.taskmanagementapi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AuthRequestDTO(
        @Email @NotBlank String email,
        @NotBlank String password
) {
}
