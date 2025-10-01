<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!-- c:out ; c:forEach etc. -->
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!-- Formato (fechas) -->
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!-- form:form -->
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!-- Para errores de renderizado en rutas PUT -->
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registro y Login</title>
</head>
<body>
    <h2>Registro</h2>
    <form:form action="/procesa/registro" method="POST" modelAttribute="nuevoUsuario">
        <div>
            <form:label path="nombre">Nombre: </form:label> <br>
            <form:input path="nombre"/>
            <form:errors path="nombre"/>
        </div>
        <div>
            <form:label path="apellido">Apellido: </form:label> <br>
            <form:input path="apellido"/>
            <form:errors path="apellido"/>
        </div>
        <div>
            <form:label path="fechaDeNacimiento">Fecha de nacimineto: </form:label> <br>
            <form:input path="fechaDeNacimiento" type="date"/>
            <form:errors path="fechaDeNacimiento"/>
        </div>
        <div>
            <form:label path="nombreUsuario">Nombre de usuario: </form:label> <br>
            <form:input path="nombreUsuario"/>
            <form:errors path="nombreUsuario"/>
        </div>
        <div>
            <form:label path="correo">Correo: </form:label> <br>
            <form:input path="correo"/>
            <form:errors path="correo"/>
        </div>
        <div>
            <form:label path="password">Contrasena: </form:label> <br>
            <form:input path="password" type="password"/>
            <form:errors path="password"/>
        </div>
        <div>
            <form:label path="confirmPassword">Confirmar Contrasena: </form:label> <br>
            <form:input path="confirmPassword" type="password"/>
            <form:errors path="confirmPassword"/>
        </div>
        
        <br>
        <button>
            Agregar
        </button>
    </form:form>
    <hr>
    <h2>Login</h2>
    <form:form action="/procesa/login" method="POST" modelAttribute="loginUsuario">
        <div>
            <form:label path="usuarioLogin" for="usuarioLogin">Nombre de usuario:</form:label><br>
            <form:input path="usuarioLogin" type="text" id="usuarioLogin" name="usuarioLogin"/>
            <form:errors path="usuarioLogin"/>
        </div>
        <div>
            <form:label path="passwordLogin" for="passwordLogin">Contrasena:</form:label><br>
            <form:input path="passwordLogin" type="password" name="passwordLogin" id="passwordLogin"/>
            <form:errors path="passwordLogin"/>
        </div><br>
        <button>
            Login
        </button>
    </form:form>
</body>
</html>