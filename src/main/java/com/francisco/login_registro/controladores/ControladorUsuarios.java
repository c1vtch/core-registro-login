package com.francisco.login_registro.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.francisco.login_registro.modelos.LoginUsuario;
import com.francisco.login_registro.modelos.Usuario;
import com.francisco.login_registro.servicios.ServicioUsuarios;

import jakarta.validation.Valid;

@Controller
public class ControladorUsuarios {
    @Autowired
    private final ServicioUsuarios servicioUsuarios;
    public ControladorUsuarios (ServicioUsuarios servicioUsuarios){
        this.servicioUsuarios = servicioUsuarios;
    }

    @GetMapping("/")
    public String index(@ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
                        @ModelAttribute("loginUsuario") LoginUsuario loginUsuario){
        return "index";
    }

    @GetMapping("/inicio")
    public String inicio(){
        return "inicio";
    }
    @PostMapping("/procesa/registro")
    public String procesaRegistro(@Valid @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
                                BindingResult validations,
                                @ModelAttribute("loginUsuario") LoginUsuario loginUsuario){
        validations = this.servicioUsuarios.validarRegistro(validations, nuevoUsuario);
        if(validations.hasErrors()){
            return "index";
        }
        this.servicioUsuarios.agregarUsuario(nuevoUsuario);
        return "redirect:/inicio";
    }

    @PostMapping("/procesa/login")
    public String procesaLogin(@Valid @ModelAttribute("loginUsuario") LoginUsuario loginUsuario,
                                BindingResult validations,
                                @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario){
        Usuario usuarioExist = this.servicioUsuarios.obtenerPorNombre(loginUsuario);
        if(usuarioExist == null){
            validations.rejectValue("passwordLogin", "errorUsuario", "credenciales incorrectas");
        }
        if(validations.hasErrors()){
            return"index";
        }
        return "redirect:/inicio";
    }
}
