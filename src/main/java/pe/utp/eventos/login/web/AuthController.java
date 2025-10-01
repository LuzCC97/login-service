package pe.utp.eventos.login.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.utp.eventos.login.dto.ApiMessage;
import pe.utp.eventos.login.dto.LoginRequest;
import pe.utp.eventos.login.dto.LoginResponse;
import pe.utp.eventos.login.service.AuthService;
import pe.utp.eventos.login.service.JwtService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest dto) {
        try {
            String token = authService.login(dto.email(), dto.password());
            return ResponseEntity.ok(LoginResponse.bearer(token, jwtService.getAccessExpSeconds()));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(401).body(new ApiMessage(ex.getMessage()));
        }
    }
}
