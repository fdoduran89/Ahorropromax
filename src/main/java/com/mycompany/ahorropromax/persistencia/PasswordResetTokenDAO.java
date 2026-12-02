package com.mycompany.ahorropromax.persistencia;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.UUID;

public class PasswordResetTokenDAO {

    public String crearToken(Long idUsuario) {
        String token = UUID.randomUUID().toString();
        String sql = "INSERT INTO password_reset_token (id_usuario, token, fecha_expiracion) VALUES (?, ?, ?)";

        try (Connection cn = ConexionDB.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, idUsuario);
            ps.setString(2, token);
            ps.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now().plusMinutes(30)));
            ps.executeUpdate();
            return token;

        } catch (SQLException e) {
            throw new RuntimeException("Error creando token: " + e.getMessage(), e);
        }
    }

    public boolean validarToken(String token) {
        String sql = "SELECT id FROM password_reset_token WHERE token = ? AND usado = FALSE AND fecha_expiracion > NOW()";

        try (Connection cn = ConexionDB.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, token);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error validando token: " + e.getMessage(), e);
        }
    }

    public Long obtenerIdUsuario(String token) {
        String sql = "SELECT id_usuario FROM password_reset_token WHERE token = ? AND usado = FALSE AND fecha_expiracion > NOW()";

        try (Connection cn = ConexionDB.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, token);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("id_usuario");
                }
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Error obteniendo usuario: " + e.getMessage(), e);
        }
    }

    public void marcarUsado(String token) {
        String sql = "UPDATE password_reset_token SET usado = TRUE WHERE token = ?";

        try (Connection cn = ConexionDB.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, token);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error marcando token: " + e.getMessage(), e);
        }
    }
}