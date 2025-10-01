package com.francisco.login_registro.modelos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginUsuario {
    @NotBlank(message = "Por favor escribe un nombre de usuario")
    @Size(min = 3, max = 15 ,message = "nombre de usuario debe tener entre 3 y 15 caracteres")
    private String usuarioLogin;
    private String passwordLogin;

    public LoginUsuario(){}

    public String getUsuarioLogin() {
        return usuarioLogin;
    }

    public void setUsuarioLogin(String usuarioLogin) {
        this.usuarioLogin = usuarioLogin;
    }

    public String getPasswordLogin() {
        return passwordLogin;
    }

    public void setPasswordLogin(String passwordLogin) {
        this.passwordLogin = passwordLogin;
    }
}
