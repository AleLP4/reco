package com.ucr.reco.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginDTO {
    @Email(message = "Correo invalido")
    @NotBlank(message = "No se puede dejar el correo en blanco")
    private String email;
    @NotBlank(message = "El password no puede quedar en blanco")
    private String password;

    public LoginDTO() {
    }

    public LoginDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public @Email(message = "Correo invalido") @NotBlank(message = "No se puede dejar el correo en blanco") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Correo invalido") @NotBlank(message = "No se puede dejar el correo en blanco") String email) {
        this.email = email;
    }

    public @NotBlank(message = "El password no puede quedar en blanco") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "El password no puede quedar en blanco") String password) {
        this.password = password;
    }
}
