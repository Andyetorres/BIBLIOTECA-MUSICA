package interfaz;

import java.util.List;

import modelo.Canción;

public interface Reproductor {

    void reproducir (List<Canción> cancións, String titulo);
    void pusar (List<Canción> cancións, String titulo);
    void mostrarCanciones (List <Canción> canciones);
    void agregarCanción(List<Canción> canciones, Canción canción);
    void eliminarCación(List<Canción> canciones, String titulo);
    void buscarCanción(List<Canción> cancións, String titulo);
}
