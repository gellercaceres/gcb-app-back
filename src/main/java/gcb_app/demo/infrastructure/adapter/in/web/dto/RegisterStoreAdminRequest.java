package gcb_app.demo.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterStoreAdminRequest(
        @NotBlank String storeName,
        @NotBlank String storeRuc,
        @NotBlank String storePhone,
        @NotBlank @Email String storeEmail,
        @NotBlank String storeAddress,
        @NotBlank String plan,
        @NotBlank String adminName,
        @NotBlank @Email String adminEmail,
        @NotBlank String adminPassword) {
}
