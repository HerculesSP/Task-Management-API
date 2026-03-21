package school.sptech.taskmanagementapi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreateDTO(
        @NotBlank @Size(min = 2, max = 255) String name,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 4, max = 20) String password
) {
}
