package com.example.pc1.DTOUser_CreateRequest;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DTOUser_CreateRequest {
    @NotNull
    @NotEmpty
    @Email
    private String email;
    @NotNull
    @NotEmpty
    @Pattern(
            regexp = "^.*[A-Z].*$",
            message = "Debe existir por lo menos una letra mayúscula"
    )
    private String firstName;
    @NotNull
    @NotEmpty
    @Pattern(
            regexp = "^.*[A-Z].*$",
            message = "Debe existir por lo menos una letra mayúscula"
    )
    private String lastName;
    @NotNull
    @NotEmpty
    @Size(
            min = 8,
            message =  "El password tiene que tener más de 8 carácteres"
    )
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[0-9]).*$",
            message = "Se debe tener mínimo una letra mayúscula y mínimo un número"
    )
    private String password;
}
