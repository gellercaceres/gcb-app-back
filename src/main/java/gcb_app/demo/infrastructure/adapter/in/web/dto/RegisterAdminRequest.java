package gcb_app.demo.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterAdminRequest(
        @NotNull Long storeId,
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank String password) {
}
