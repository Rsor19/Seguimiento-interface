package co.edu.uniquindio.poo.Model;

public class Push implements Notificacion{
    @Override
    public EstadoNoticia enviar(Noticia noticia, String dispositivo) {
        System.out.println("Enviando push a: " + dispositivo +  noticia.getTitulo());
        return EstadoNoticia.ENVIADA;
    }
}
