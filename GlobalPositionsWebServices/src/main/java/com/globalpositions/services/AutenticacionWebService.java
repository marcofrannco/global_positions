package com.globalpositions.services;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Servicio web de autenticacion y registro de usuarios para GLOBAL POSITIONS.
 * Expone metodos reutilizables para registro de cuentas, inicio de sesion
 * y validaciones de formato, duplicidad y credenciales.
 *
 * @author Marco Eduardo Franco Diaz
 */
@WebService(serviceName = "AutenticacionGlobalPositionsService")
@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AutenticacionWebService {

    private static final Map<String, Usuario> USUARIOS_POR_CORREO = new HashMap<>();
    private static final Pattern PATRON_CORREO =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static int secuenciaId = 1;

    static {
        USUARIOS_POR_CORREO.put(
                "marco.franco@globalpositions.com",
                new Usuario(secuenciaId++, "Marco Eduardo Franco Diaz",
                        "marco.franco@globalpositions.com", "ClaveSegura2026!", "CANDIDATO")
        );
    }

    /**
     * Valida campos obligatorios, formato de correo y longitud minima de contrasena.
     */
    @WebMethod(operationName = "validarDatosRegistro")
    public String validarDatosRegistro(String nombreCompleto, String correo, String password) {
        if (nombreCompleto == null || nombreCompleto.trim().length() < 3) {
            return "ERROR: El nombre completo debe tener al menos 3 caracteres.";
        }
        if (correo == null || !PATRON_CORREO.matcher(correo.trim()).matches()) {
            return "ERROR: El correo electronico no tiene un formato valido.";
        }
        if (password == null || password.length() < 8) {
            return "ERROR: La contrasena debe tener minimo 8 caracteres.";
        }
        return "VALIDO";
    }

    /**
     * Servicio web para el registro de usuarios en GLOBAL POSITIONS.
     */
    @POST
    @Path("/registro")
    @WebMethod(operationName = "registrarUsuario")
    public Response registrarUsuario(
            @WebParam(name = "nombreCompleto") String nombreCompleto,
            @WebParam(name = "correo") String correo,
            @WebParam(name = "password") String password,
            @WebParam(name = "perfil") String perfil) {

        String validacion = validarDatosRegistro(nombreCompleto, correo, password);
        if (!"VALIDO".equals(validacion)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"status\": \"ERROR\", \"mensaje\": \"" + validacion + "\"}")
                    .build();
        }

        String correoNormalizado = correo.trim().toLowerCase();
        if (USUARIOS_POR_CORREO.containsKey(correoNormalizado)) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("{\"status\": \"ERROR\", \"mensaje\": \"El correo ya se encuentra registrado en GLOBAL POSITIONS.\"}")
                    .build();
        }

        String rolFinal = (perfil == null || perfil.trim().isEmpty()) ? "CANDIDATO" : perfil.trim().toUpperCase();
        Usuario nuevoUsuario = new Usuario(
                secuenciaId++,
                nombreCompleto.trim(),
                correoNormalizado,
                password,
                rolFinal
        );
        USUARIOS_POR_CORREO.put(correoNormalizado, nuevoUsuario);

        return Response.status(Response.Status.CREATED)
                .entity("{\"status\": \"OK\", \"mensaje\": \"Usuario registrado exitosamente.\", \"idUsuario\": "
                        + nuevoUsuario.getId() + ", \"correo\": \"" + nuevoUsuario.getCorreo()
                        + "\", \"perfil\": \"" + nuevoUsuario.getPerfil() + "\"}")
                .build();
    }

    /**
     * Servicio web para el inicio de sesion verificando correo y contrasena.
     */
    @POST
    @Path("/login")
    @WebMethod(operationName = "iniciarSesion")
    public Response iniciarSesion(
            @WebParam(name = "correo") String correo,
            @WebParam(name = "password") String password) {

        if (correo == null || correo.trim().isEmpty() || password == null || password.isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"status\": \"ERROR\", \"mensaje\": \"Debe ingresar correo y contrasena.\"}")
                    .build();
        }

        if (!PATRON_CORREO.matcher(correo.trim()).matches()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"status\": \"ERROR\", \"mensaje\": \"Formato de correo electronico invalido.\"}")
                    .build();
        }

        String correoNormalizado = correo.trim().toLowerCase();
        Usuario usuario = USUARIOS_POR_CORREO.get(correoNormalizado);

        if (usuario == null || !usuario.getPassword().equals(password)) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"status\": \"ERROR\", \"mensaje\": \"Credenciales incorrectas. Verifique correo y contrasena.\"}")
                    .build();
        }

        return Response.status(Response.Status.OK)
                .entity("{\"status\": \"OK\", \"mensaje\": \"Inicio de sesion exitoso.\", \"usuario\": \""
                        + usuario.getNombreCompleto() + "\", \"perfil\": \"" + usuario.getPerfil() + "\"}")
                .build();
    }
}
