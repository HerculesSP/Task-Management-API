package school.sptech.taskmanagementapi.service;

import jakarta.persistence.EntityExistsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import school.sptech.taskmanagementapi.domain.User;
import school.sptech.taskmanagementapi.dto.mapper.UserMapper;
import school.sptech.taskmanagementapi.dto.request.UserCreateDTO;
import school.sptech.taskmanagementapi.dto.response.UserResponseDTO;
import school.sptech.taskmanagementapi.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO createUser (UserCreateDTO userCreateDTO){
        if (userRepository.existsUserByEmail(userCreateDTO.email())){
            throw new EntityExistsException();
        }
        User user = UserMapper.createDTOToUser(userCreateDTO);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return UserMapper.toResponse(user);
    }
}
