package school.sptech.taskmanagementapi.dto.mapper;

import school.sptech.taskmanagementapi.domain.Role;
import school.sptech.taskmanagementapi.domain.User;
import school.sptech.taskmanagementapi.dto.request.UserCreateDTO;
import school.sptech.taskmanagementapi.dto.response.UserResponseDTO;

public class UserMapper {

    public static User createDTOToUser(UserCreateDTO userCreateDTO) {

        return User.builder()
                .email(userCreateDTO.email())
                .role(Role.USER)
                .name(userCreateDTO.name())
                .password(userCreateDTO.password())
                .build();
    }

    public static UserResponseDTO toResponse (User user) {
        return new UserResponseDTO(
                user.getName(),
                user.getEmail(),
                user.getRole().name()
        );
    }
}
