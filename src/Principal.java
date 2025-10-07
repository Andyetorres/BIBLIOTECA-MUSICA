import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import interfaz.Reproductor;
import modelo.Canción;
import servicio.ReproductorCanción;

public class Principal {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        List<Canción> canciones = new ArrayList<>();
        Reproductor reproductor = new ReproductorCanción();

        boolean continuar = true;

        while (continuar){
            System.out.println("""
                    *** Menú Bliblioteca ***
                    Seleccione una opción
                    1. Agregar canción
                    2. Mostrar caniones
                    3. Eliminar canción
                    4. Reproducir canción
                    5. Pausar canción
                    6. Buscar canción
                    7. Salir
                    """);

            int opción = sc.nextInt();
            sc.nextLine();

            switch (opción) {
                case 1:
                    System.out.println("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.println("Artista: ");
                    String artista = sc.nextLine();
                    System.out.println("Duración: ");
                    int duración = sc.nextInt();
                    reproductor.agregarCanción(canciones, new Canción(titulo,artista,duración));
                    break;

                case 2:
                    System.out.println("Lista de canciones");
                    reproductor.mostrarCanciones(canciones);
                    break;
                
                case 3:
                    System.out.println("Digite el titulo de la canción a eliminar: ");
                    String buscar = sc.nextLine();
                    reproductor.eliminarCación(canciones, buscar);
                    break;

                case 4:

                    System.out.println("Digite la canción que desea escuchar");
                    String escuchar = sc.nextLine();
                    reproductor.reproducir(canciones, escuchar);

                    break;

                case 5:

                    System.out.println("Digite el titulo de la canción que desea pausar");
                    String pusar = sc.nextLine();
                    reproductor.pusar(canciones, pusar);
                    break;

                case 6:

                    System.out.println("Titulo de la canción a buscar: ");
                    String busqueda = sc.nextLine();
                    reproductor.buscarCanción(canciones, busqueda);
                    break;

                case 7:

                    continuar = false;
                    break;
            
                default:
                    System.out.println("Opción invalida");
                    break;
            }
        }
        sc.close();
        System.out.println("!Gracias por usar la biblioteca musical");

    }
}
