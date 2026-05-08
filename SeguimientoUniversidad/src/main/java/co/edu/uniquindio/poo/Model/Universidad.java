package co.edu.uniquindio.poo.Model;
import java.util.ArrayList;
public class Universidad {

    private String nombre;
    private ArrayList<Noticia> listaNoticias;
    private ArrayList<Notificacion> metodosDisponibles;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.listaNoticias = new ArrayList<>();
        this.metodosDisponibles = new ArrayList<>();
    }


    public void crearNoticia(String titulo, String descripcion) {
        Noticia nueva = new Noticia(titulo, descripcion);
        listaNoticias.add(nueva);
    }

    public void procesarNotificacion(Noticia noticia, Notificacion metodo, String destino) {
        System.out.println("--- Sistema de Notificaciones " + nombre + " ---");

        EstadoNoticia resultado = metodo.enviar(noticia, destino);
        noticia.setEstado(resultado);

        System.out.println("Resultado: La noticia ahora está en estado: " + noticia.getEstado());
    }

    public ArrayList<Noticia> getListaNoticias() {
        return listaNoticias;
    }
}
