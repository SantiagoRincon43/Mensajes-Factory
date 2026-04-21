/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notificaciones;

/**
 *
 * @author Santiago
 */
public class Main {
    public static void main(String[] args) {

        String[] tipos = {"EMAIL", "SMS", "WHATSAPP"};

        for (String tipo : tipos) {
            Notificacion notif = NotificacionFactory.crearNotificacion(tipo);
            notif.enviar("usuario@gmail.com", "Hola envio este mensaje para.....");
            System.out.println();
        }
    }
}