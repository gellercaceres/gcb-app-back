package gcb_app.demo.infrastructure.adapter.in.web.dto;

public record AuthResponse(
        String token,
        Long userId,
        Long storeId,
        String email,
        String role) {
}
