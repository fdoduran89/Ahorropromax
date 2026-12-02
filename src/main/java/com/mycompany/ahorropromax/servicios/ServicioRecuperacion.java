package com.mycompany.ahorropromax.servicios;

import com.mycompany.ahorropromax.negocio.Usuario;
import com.mycompany.ahorropromax.persistencia.PasswordResetTokenDAO;
import com.mycompany.ahorropromax.persistencia.UsuarioDAO;

public class ServicioRecuperacion {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final PasswordResetTokenDAO tokenDAO = new PasswordResetTokenDAO();
    private final ServicioEmail emailService = new ServicioEmail();

    /**
     * Recibe SOLO la cédula. Busca al usuario y envía el correo.
     */
    public String solicitarRecuperacion(String cedula) {
        Usuario usuario = usuarioDAO.buscarPorUsername(cedula);
        
        if (usuario == null) {
            return "El usuario no existe.";
        }
        if (!usuario.isActivo()) {
            return "El usuario se encuentra inactivo. Contacte al administrador.";
        }

        // Obtener el correo asociado a la persona
        String correo = usuarioDAO.obtenerCorreoPorIdPersona(usuario.getIdPersona());
        if (correo == null || correo.isEmpty()) {
            return "El usuario no tiene un correo registrado.";
        }

        // Generar token y guardarlo en BD
        String token = tokenDAO.crearToken(usuario.getId());
        
        // Enviar el correo
        try {
            emailService.enviarCorreoRecuperacion(correo, token);
            return "OK"; // Éxito
        } catch (Exception e) {
            e.printStackTrace();
            return "Error al enviar el correo. Intente más tarde.";
        }
    }

    public boolean cambiarPasswordConToken(String token, String nuevaPassword) {
        if (tokenDAO.validarToken(token)) {
            Long idUsuario = tokenDAO.obtenerIdUsuario(token);
            if (idUsuario != null) {
                String hash = com.mycompany.ahorropromax.negocio.HashUtil.sha256(nuevaPassword);
                usuarioDAO.actualizarPassword(idUsuario, hash);
                tokenDAO.marcarUsado(token);
                return true;
            }
        }
        return false;
    }
}