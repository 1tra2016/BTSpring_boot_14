package springboot.ss14.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import springboot.ss14.dto.user.RegisterRequest;
import springboot.ss14.dto.Response.JwtResponse;
import springboot.ss14.service.IAuthService;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest req
    ) {
        authService.register(req.getUsername(), req.getPassword());
        return "Register success";
    }

    @PostMapping("/login")
    public JwtResponse login(
            @RequestBody RegisterRequest req
    ) {
        return authService.login(req.getUsername(), req.getPassword());
    }
}