package pe.utp.eventos.login.dto;

public record LoginResponse(String accessToken, String tokenType, long expiresInSeconds) {
    public static LoginResponse bearer(String token, long expSec) {
        return new LoginResponse(token, "Bearer", expSec);
    }
}
