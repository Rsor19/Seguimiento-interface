package co.edu.uniquindio.poo.Model;

public class Email implements Notificacion{
    @Override
    public EstadoNoticia enviar(Noticia noticia, String email) {
        System.out.println("Enviando Email a: " + email +  noticia.getTitulo());
        return EstadoNoticia.ENVIADA;
    }
}
