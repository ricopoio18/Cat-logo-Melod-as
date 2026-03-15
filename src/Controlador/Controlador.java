package Controlador;

import Modelo.Melodia;
import Modelo.Catalogo;
import Vista.Vista;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Clase Controlador del sistema de catálogo de melodías.
 *
 * En el patrón MVC, el controlador se encarga de:
 * - Recibir las acciones del usuario desde la Vista
 * - Solicitar operaciones al Modelo
 * - Enviar los resultados nuevamente a la Vista para mostrarlos
 */
public class Controlador {

    // Referencia al modelo (donde están los datos)
    private Catalogo modelo;

    // Referencia a la vista (interfaz con el usuario)
    private Vista vista;

    /**
     * Constructor del controlador.
     * Inicializa el modelo y la vista que se utilizarán.
     *
     * @param modelo catálogo de melodías
     * @param vista interfaz de usuario
     */
    public Controlador(Catalogo modelo, Vista vista){
        this.modelo = modelo;
        this.vista = vista;
    }

    /**
     * Permite capturar una nueva melodía desde la vista
     * y enviarla al modelo para almacenarla.
     */
    public void insertarNuevaMelodia(){
        Melodia melodia = vista.capturarMelodia();
        boolean bandera = modelo.agregarMelodia(melodia);
        vista.exitoInsertar(bandera);
    }

    /**
     * Solicita al modelo todas las melodías almacenadas
     * y las muestra mediante la vista.
     */
    public void mostrarMelodias(){
        String cadena = modelo.mostrarColeccion();
        vista.mostrarTodasLasMelodias(cadena);
    }

    /**
     * Método principal de control del sistema.
     * Ejecuta el menú en un ciclo hasta que el usuario
     * decida salir del programa.
     */
    public void iniciar(){
        int opcion;

        do{
            opcion = vista.mostrarMenu();

            switch (opcion) {

                case 1:
                    insertarNuevaMelodia();
                    break;

                case 2:
                    mostrarMelodias();
                    break;

                case 3:
                    mostrarCantidadXGenero();
                    break;

                case 4:
                    mostrarGenerosColeccion();
                    break;

                case 5:
                    mostrarMelodiasDeUnGenero();
                    break;

                case 6:
                    mostrarValorColeccion();
                    break;

                case 7:
                    mostrarCantantesConMelodias();
                    break;

                case 8:
                    buscarMelodia();
                    break;

                case 9:
                    eliminarMelodia();
                    break;

                case 10:
                    mostrarMelodiasDeUnArtista();
                    break;

                case 11:
                    corregirDatosMelodia();
                    break;

                case 12:
                    System.out.println("ADIOS");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        }while (opcion != 12);
    }

    /**
     * Obtiene del modelo la cantidad de melodías por género
     * y las muestra en la vista.
     */
    public void mostrarCantidadXGenero(){
        HashMap<String,Integer> hm = modelo.cantidadGeneroMelodias();
        vista.mostrarHashMap(hm);
    }

    /**
     * Muestra todos los géneros musicales presentes
     * en el catálogo de melodías.
     */
    public void mostrarGenerosColeccion(){
        HashSet<String> hs = modelo.recuperarTodosLosGeneros();
        vista.mostrarHashSet(hs);
    }

    /**
     * Permite al usuario buscar todas las melodías
     * pertenecientes a un género específico.
     */
    public void mostrarMelodiasDeUnGenero(){
        String genero = vista.leeCadena("Género");
        ArrayList<Melodia> canciones = modelo.obtenerMelodiasUnGenero(genero);
        vista.mostrarCancionesUnGenero(canciones,genero);
    }

    /**
     * Calcula y muestra el valor total de todas
     * las melodías almacenadas en el catálogo.
     */
    public void mostrarValorColeccion(){
        vista.mostrarValorDeColeccion(modelo.valorColeccion());
    }

    /**
     * Permite eliminar una melodía del catálogo
     * buscando por su nombre.
     */
    public void eliminarMelodia(){
        String nombre = vista.leeCadena("nombre de la melodía");
        modelo.eliminarMelodiaPorNombre(nombre);
    }

    /**
     * Busca una melodía específica por su nombre
     * y muestra su información en pantalla.
     */
    public void buscarMelodia(){
        String nombre = vista.leeCadena("nombre de la melodía");
        Melodia m = modelo.mostrarInformaciónMelodiaPorNombre(nombre);
        vista.mostrarMelodia(m);
    }

    /**
     * Muestra cuántos cantantes tienen melodías
     * en el catálogo y cuáles son.
     */
    public void mostrarCantantesConMelodias(){
        HashSet<String> hs = modelo.cuantosYCualesCantantesTienenMelodias();
        vista.mostrarCuantosYCualesCantantesTienenCancion(hs);
    }

    /**
     * Muestra todas las melodías pertenecientes
     * a un artista específico.
     */
    public void mostrarMelodiasDeUnArtista(){
        String artista = vista.leeCadena("nombre del artista");
        ArrayList<Melodia> canciones = modelo.obtenerMelodiasUnArtista(artista);
        vista.mostrarMelodiasArtista(canciones, artista);
    }

    /**
     * Permite modificar algún dato de una melodía existente.
     * El usuario indica qué campo desea modificar y el nuevo valor.
     */
    public void corregirDatosMelodia(){
        String nombre = vista.leeCadena("nombre de la melodía");
        String dato = vista.leeCadena("dato a modificar");
        String nuevoDato = vista.leeCadena("nuevo valor");

        modelo.corregirDatosdeMelodia(nombre,dato,nuevoDato);
    }
}

