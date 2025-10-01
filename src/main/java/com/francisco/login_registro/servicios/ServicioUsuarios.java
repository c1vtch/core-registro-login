package com.francisco.login_registro.servicios;




import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.francisco.login_registro.modelos.LoginUsuario;
import com.francisco.login_registro.modelos.Usuario;
import com.francisco.login_registro.repositorios.RepositorioUsuarios;

@Service
public class ServicioUsuarios {
    @Autowired
    private final RepositorioUsuarios repositorioUsuarios;

    public ServicioUsuarios(RepositorioUsuarios repositorioUsuarios){
        this.repositorioUsuarios = repositorioUsuarios;
    }


    
    public Usuario agregarUsuario(Usuario nuevoUsuario){
        String encrypted = BCrypt.hashpw(nuevoUsuario.getPassword(), BCrypt.gensalt());
        nuevoUsuario.setPassword(encrypted);
        return this.repositorioUsuarios.save(nuevoUsuario);
    }

    public BindingResult validarRegistro(BindingResult validations, Usuario usuario){
        if(! usuario.getPassword().equals(usuario.getConfirmPassword())){
            validations.rejectValue("confirmPassword", "noCoincideContrasena", "contrasena no coincide");
        }
        return validations;
    }

    public Usuario obtenerUsuarioYContrasena(LoginUsuario loginUsuario){
        return this.repositorioUsuarios.findByNombreUsuarioAndPassword(loginUsuario.getUsuarioLogin(), loginUsuario.getPasswordLogin());
    }

    public Usuario obtenerPorNombre(LoginUsuario loginUsuario){
        Usuario usuarioActual = this.repositorioUsuarios.findByNombreUsuario(loginUsuario.getUsuarioLogin());
        if(usuarioActual != null){
            if(BCrypt.checkpw(loginUsuario.getPasswordLogin(), usuarioActual.getPassword())){
                return usuarioActual;
            }
        }
        return null;
    }

    
}
