package school.sptech.taskmanagementapi.service;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import school.sptech.taskmanagementapi.security.JwtService;

@Service
public class AuthenticationService {
    private final JwtService jwtService;

    public AuthenticationService(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    public String authenticate(Authentication authentication){
        return jwtService.generateToken(authentication);
    }
}
