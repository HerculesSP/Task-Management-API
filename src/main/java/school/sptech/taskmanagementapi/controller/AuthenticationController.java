package school.sptech.taskmanagementapi.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import school.sptech.taskmanagementapi.dto.request.AuthRequestDTO;
import school.sptech.taskmanagementapi.dto.response.AuthResponseDTO;
import school.sptech.taskmanagementapi.security.UserAuthenticated;
import school.sptech.taskmanagementapi.service.AuthenticationService;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationController(AuthenticationService authenticationService, AuthenticationManager authenticationManager) {
        this.authenticationService = authenticationService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> authenticate(
            @Valid @RequestBody AuthRequestDTO request
            ){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );
        String token = authenticationService.authenticate(authentication);
        UserAuthenticated userDetails = (UserAuthenticated) authentication.getPrincipal();

        return ResponseEntity.ok(new AuthResponseDTO(
                token,
                userDetails.getUsername(),
                userDetails.getPassword()
        ));
    }
}
