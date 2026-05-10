package com.example.pc1.Auth;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DTO_LoginRequest {
    @NotEmpty(message = "Email requerido")
    @NotNull(message = "Email requerido")
    @Email(message = "Formato invalido")
    private String email;
    @NotEmpty(message = "Password requerido")
    @NotNull(message = "Password requerido")
    private String password;
}
