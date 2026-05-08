package co.edu.uniquindio.poo.Model;

public class SMS implements  Notificacion{

    @Override
    public EstadoNoticia enviar(Noticia noticia, String telefono) {
        System.out.println("Enviando SMS a: " + telefono +  noticia.getTitulo());
        return EstadoNoticia.ENVIADA;
    }
}
