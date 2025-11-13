package pe.utp.eventos.login.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.utp.eventos.login.domain.User;
import pe.utp.eventos.login.repo.UserRepository;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public String login(String email, String rawPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Credenciales inválidas"));


        if (!user.isEnabled()) {
            throw new IllegalArgumentException("Usuario deshabilitado");
        }

        if (!passwordEncoder.matches(rawPassword, user.getPasswordHash())) {
            throw new IllegalArgumentException("Credenciales inválidas");
        }

        // Claims recomendadas
        Map<String,Object> claims = Map.of(
                "type", "access",
                "uid", user.getId(),
                "name", user.getNombre()
        );

        return jwtService.generateAccessToken(user.getEmail(), claims);
    }
}
