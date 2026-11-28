package com.mycompany.ahorropromax.negocio;

/**
 * Representa las credenciales de acceso al sistema.
 */
public class Usuario {

    private Long id;
    private Long idPersona;
    private String username;     // Cédula
    private String passwordHash; // SHA-256
    private Rol rol;
    private boolean activo;

    public Usuario() {
    }

    public Usuario(Long idPersona, String username, String passwordHash, Rol rol) {
        this.idPersona = idPersona;
        this.username = username;
        this.passwordHash = passwordHash;
        this.rol = rol;
        this.activo = true;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getIdPersona() { return idPersona; }
    public void setIdPersona(Long idPersona) { this.idPersona = idPersona; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return "Usuario{" +
                "username='" + username + '\'' +
                ", rol=" + rol +
                ", activo=" + activo +
                '}';
    }
}