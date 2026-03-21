package school.sptech.taskmanagementapi.dto.response;

public record AuthResponseDTO(
   String token,
   String email,
   String role
) {}
