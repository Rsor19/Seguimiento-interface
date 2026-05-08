package co.edu.uniquindio.poo.app;
import co.edu.uniquindio.poo.Model.*;
import javax.swing.*;
public class App {

    public static void main(String[] args) {

        Universidad universidad = new Universidad("Universidad del Quindío");

        String titulo = JOptionPane.showInputDialog("Ingrese el título de la noticia:");
        String desc = JOptionPane.showInputDialog("Ingrese la descripción de la noticia:");

        universidad.crearNoticia(titulo, desc);
        Noticia noticiaActual = universidad.getListaNoticias().get(universidad.getListaNoticias().size() - 1);


        String[] opciones = {"Email", "SMS", "Push Móvil"};
        int seleccion = JOptionPane.showOptionDialog(
                null,
                "Seleccione el método de envío para la noticia: " + titulo,
                "Sistema de Notificaciones",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        Notificacion metodoElegido = null;
        String destino = "";

        switch (seleccion) {
            case 0:
                metodoElegido = new Email();
                destino = JOptionPane.showInputDialog("Ingrese el correo electrónico:");
                break;
            case 1:
                metodoElegido = new SMS();
                destino = JOptionPane.showInputDialog("Ingrese el número de teléfono:");
                break;
            case 2:
                metodoElegido = new Push();
                destino = JOptionPane.showInputDialog("Ingrese el ID del dispositivo:");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Operación cancelada.");
                return;
        }

        if (metodoElegido != null && destino != null && !destino.isEmpty()) {
            universidad.procesarNotificacion(noticiaActual, metodoElegido, destino);

            String mensajeFinal = "Noticia Enviada:\n" +
                    "Noticia: " + noticiaActual.getTitulo() + "\n" +
                    "Destino: " + destino + "\n" +
                    "Estado final: " + noticiaActual.getEstado();

            JOptionPane.showMessageDialog(null, mensajeFinal, "Confirmación de Envío", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Datos de destino no válidos.");
        }
    }
}
