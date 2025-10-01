package com.francisco.login_registro.modelos;


import jakarta.persistence.Transient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @Size(min = 3, max = 15 ,message = "nombre de usuario debe tener entre 3 y 15 caracteres")
    private String nombreUsuario;


    @NotBlank(message = "Por favor proporciona una contrasena")
    @Size(min=8, message="La contrasena debe ser de al menos 8 caracteres")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$", message = "Mínima longitud de 8 caracteres, incluir mayúscula, minúscula y un número")
    private String password;

    @Transient
    private String confirmPassword;

    @Email
    private String correo;

    // datos de usuario

    @Size(min = 3, message = "nombre debe tener al menos 3 caracteres")
    @Pattern(regexp = "^[a-zA-Z]{3,}$", message = "Solo letras permitidas")
    private String nombre;

    @Size(min = 3, message = "Apellido debe tener al menos 3 caracteres")
    @Pattern(regexp = "^[a-zA-Z]{3,}$", message = "Solo letras permitidas")
    private String apellido;

    @Past
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date fechaDeNacimiento;

    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "fecha_creacion",updatable = false)
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date fechaDeCreacion;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "fecha_actualizacion")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date fechaDeActualizacion;

    @PrePersist
    private void onCreate(){
        this.fechaDeCreacion = new Date();
        this.fechaDeActualizacion = new Date();
    }

    @PreUpdate
    private void onUpdate(){
        this.fechaDeActualizacion = new Date();
    }

    public Usuario(){};


    //Getters And Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Date getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public void setFechaDeNacimiento(Date fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public Date getFechaDeCreacion() {
        return fechaDeCreacion;
    }

    public void setFechaDeCreacion(Date fechaDeCreacion) {
        this.fechaDeCreacion = fechaDeCreacion;
    }

    public Date getFechaDeActualizacion() {
        return fechaDeActualizacion;
    }

    public void setFechaDeActualizacion(Date fechaDeActualizacion) {
        this.fechaDeActualizacion = fechaDeActualizacion;
    }

    
}
