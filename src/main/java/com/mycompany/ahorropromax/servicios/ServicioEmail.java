package com.mycompany.ahorropromax.servicios;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class ServicioEmail {

    // ⚠️ CONFIGURACIÓN DE GMAIL
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String SMTP_PORT = "587";
    private static final String SMTP_USER = "misprompt89@gmail.com"; 
    // Pega aquí la Contraseña de Aplicación de 16 caracteres generada en Google
    private static final String SMTP_PASS = "nurs ehih sjin clby"; 

    public void enviarCorreoRecuperacion(String destinatario, String token) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SMTP_USER, SMTP_PASS);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(SMTP_USER));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            message.setSubject("Recuperación de Contraseña - Banco BBC");

            String enlace = "http://localhost:8090/AhorroPromax/restablecer-password?token=" + token;
            
            String cuerpo = "Hola,\n\n" +
                    "Has solicitado restablecer tu contraseña en el sistema Ahorro Promax.\n\n" +
                    "Haz clic en el siguiente enlace para crear una nueva contraseña:\n" +
                    enlace + "\n\n" +
                    "Este enlace expirará en 30 minutos.\n\n" +
                    "Si no solicitaste este cambio, ignora este mensaje.\n\n" +
                    "Banco BBC - Sistema de Libranzas";

            message.setText(cuerpo);
            Transport.send(message);

        } catch (MessagingException e) {
            throw new RuntimeException("Error enviando correo: " + e.getMessage(), e);
        }
    }
}