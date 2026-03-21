package school.sptech.taskmanagementapi.dto.response;

public record AuthResponse (
   String token,
   String email,
   String role
) {}
