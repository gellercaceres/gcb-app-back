package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.AuthService;
import gcb_app.demo.infrastructure.adapter.in.web.dto.AuthResponse;
import gcb_app.demo.infrastructure.adapter.in.web.dto.LoginRequest;
import gcb_app.demo.infrastructure.adapter.in.web.dto.RegisterAdminRequest;
import gcb_app.demo.infrastructure.adapter.in.web.dto.RegisterStoreAdminRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register-store-admin")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse registerStoreAdmin(@Valid @RequestBody RegisterStoreAdminRequest request) {
        return authService.registerStoreWithAdmin(request);
    }

    @PostMapping("/register-admin")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse registerAdmin(@Valid @RequestBody RegisterAdminRequest request) {
        return authService.registerAdmin(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
