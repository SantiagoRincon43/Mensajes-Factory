/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notificaciones;

/**
 *
 * @author Santiago
 */
public class NotificacionFactory {

    public static Notificacion crearNotificacion(String tipo) {
        switch (tipo.toUpperCase()) {
            case "EMAIL":
                return new NotificacionEmail();
            case "SMS":
                return new NotificacionSMS();
            case "WHATSAPP":
                return new NotificacionWhatsApp();
            default:
                throw new IllegalArgumentException("Tipo de notificación no soportado: " + tipo);
        }
    }
}