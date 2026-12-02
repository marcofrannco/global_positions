package com.globalpositions.services;

/**
 * Modelo que representa un usuario registrado en GLOBAL POSITIONS.
 *
 * @author Marco Eduardo Franco Diaz
 */
public class Usuario {

    private int id;
    private String nombreCompleto;
    private String correo;
    private String password;
    private String perfil;

    public Usuario() {
    }

    public Usuario(int id, String nombreCompleto, String correo, String password, String perfil) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.password = password;
        this.perfil = perfil;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }
}
