package servicio;

import java.util.List;

import interfaz.Reproductor;
import modelo.Canción;

public class ReproductorCanción implements Reproductor{

    @Override
    public void reproducir(List<Canción> cancións, String titulo) {
    
        for(Canción c: cancións){

            if(c.getTitulo().equalsIgnoreCase(titulo)){
                System.out.println("Reproduciendo canción: "+ titulo + "\n");
                return;
            }
        }
        System.out.println("Canción no encontrada con el titulo: " + titulo + "\n");
    }

    @Override
    public void pusar(List<Canción> cancións, String titulo) {
        for(Canción c: cancións){

            if(c.getTitulo().equalsIgnoreCase(titulo)){
                System.out.println("Pausando canción: "+ titulo + "\n");
                return;
            }
        }
        System.out.println("Canción no encontrada con el titulo: " + titulo + "\n");
    }

    @Override
    public void mostrarCanciones(List<Canción> canciones) {
        
        if (canciones.isEmpty()){
            System.out.println("No hay canciones" + "\n");
        } else {
            for (int i = 0; i < canciones.size(); i++) {
                System.out.println(i + 1 + ". "+
                canciones.get(i).mostrarInfo());
            }
        }
    }

    @Override
    public void agregarCanción(List<Canción> canciones, Canción canción) {
    
        canciones.add(canción);
        System.out.println("se guardo la canción \n");
    }

    @Override
    public void eliminarCación(List<Canción> canciones, String titulo) {
 
        canciones.removeIf(c -> c.getTitulo().equalsIgnoreCase(titulo));
        System.out.println("la canción fue eliminada exitosamente \n");
    }

    @Override
    public void buscarCanción(List<Canción> cancións, String titulo) {

        for(Canción c: cancións){

            if(c.getTitulo().equalsIgnoreCase(titulo)){
                System.out.println("Canción encontrada: "+ c.mostrarInfo() + "\n");
                return;
            }
        }
        System.out.println("Lo sentimos, la canción ingresada no se a podido encontrar \n");
    }
    
}
