package school.sptech.taskmanagementapi.service;

import jakarta.persistence.EntityExistsException;
import org.springframework.stereotype.Service;
import school.sptech.taskmanagementapi.domain.User;
import school.sptech.taskmanagementapi.dto.mapper.UserMapper;
import school.sptech.taskmanagementapi.dto.request.UserCreateDTO;
import school.sptech.taskmanagementapi.dto.response.UserResponseDTO;
import school.sptech.taskmanagementapi.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDTO createUser (UserCreateDTO userCreateDTO){
        if (userRepository.existsUserByEmail(userCreateDTO.email())){
            throw new EntityExistsException();
        }
        User user = userRepository.save(UserMapper.createDTOToUser(userCreateDTO));

        return UserMapper.toResponse(user);
    }
}
