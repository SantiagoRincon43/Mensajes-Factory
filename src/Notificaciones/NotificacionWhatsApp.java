/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notificaciones;

/**
 *
 * @author Santiago
 */
public class NotificacionWhatsApp implements Notificacion {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("WHATSAPP enviado a: " + destinatario);
        System.out.println("   Mensaje: " + mensaje);
    }
}