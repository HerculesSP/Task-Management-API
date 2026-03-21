package school.sptech.taskmanagementapi.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import school.sptech.taskmanagementapi.dto.request.UserCreateDTO;
import school.sptech.taskmanagementapi.dto.response.UserResponseDTO;
import school.sptech.taskmanagementapi.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> createUser(
            @RequestBody @Valid UserCreateDTO userCreateDTO
            ){
        return ResponseEntity.status(201).body(userService.createUser(userCreateDTO));
    }
}
