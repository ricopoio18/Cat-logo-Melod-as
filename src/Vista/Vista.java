package Vista;

import Modelo.Melodia;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

/**
 * Clase Vista dentro del patrón MVC.
 *
 * Esta clase se encarga de toda la interacción con el usuario:
 * - Mostrar información en pantalla
 * - Capturar datos introducidos por el usuario
 * - Presentar menús y resultados de consultas
 */
public class Vista {

    /**
     * Captura desde teclado los datos necesarios para crear una melodía.
     *
     * @return objeto Melodia con la información introducida por el usuario
     */
    public Melodia capturarMelodia(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe el nombre de la canción: ");
        String nombre = sc.nextLine();

        System.out.println("Escribe el nombre del compositor: ");
        String compositor = sc.nextLine();

        System.out.println("Escribe el año de publicación de la canción: ");
        int año = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        System.out.println("Escribe el género musical de la canción: ");
        String generoMusical = sc.nextLine();

        System.out.println("Escribe el nombre del cantante de la canción: ");
        String cantante = sc.nextLine();

        System.out.println("Escribe el precio de la canción: ");
        float precio = sc.nextFloat();
        sc.nextLine(); // limpiar buffer

        System.out.println("Escribe el formato de la canción: ");
        String formato = sc.nextLine();

        Melodia melodia = new Melodia(nombre,compositor,año,generoMusical,cantante,precio,formato);
        return melodia;
    }

    /**
     * Muestra un mensaje indicando si la melodía fue agregada correctamente.
     *
     * @param bandera true si se agregó, false si ya existía
     */
    public void exitoInsertar(boolean bandera){
        String cadena = bandera ?
                "Se agregó una nueva melodia" :
                "La melodia ya está dentro de la colección";
        System.out.println(cadena);
    }

    /**
     * Muestra todas las melodías registradas en el catálogo.
     *
     * @param cadenaMelodias cadena con la información de todas las melodías
     */
    public void mostrarTodasLasMelodias(String cadenaMelodias){
        System.out.println("\n===== COLECCIÓN DE MELODÍAS =====");
        System.out.println(cadenaMelodias);
    }

    /**
     * Muestra el menú principal del sistema y captura la opción del usuario.
     *
     * @return número de opción seleccionada
     */
    public int mostrarMenu() {
        int op = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== CATÁLOGO DE MELODÍAS =====");
        System.out.println("1. Ingresar una melodía");
        System.out.println("2. Mostrar todas las melodías");
        System.out.println("3. Mostrar cantidad de melodías por género");
        System.out.println("4. Mostrar géneros de la colección");
        System.out.println("5. Mostrar melodías de un género");
        System.out.println("6. Mostrar valor total de la colección");
        System.out.println("7. Mostrar cantantes con melodías");
        System.out.println("8. Buscar una melodía por nombre");
        System.out.println("9. Eliminar una melodía");
        System.out.println("10. Mostrar melodías de un artista");
        System.out.println("11. Corregir datos de una melodía");
        System.out.println("12. Salir");

        System.out.print("Ingresa una opción: ");
        op = sc.nextInt();

        return op;
    }

    /**
     * Muestra un HashMap con la cantidad de melodías por género.
     *
     * @param hm mapa donde la clave es el género y el valor la cantidad de canciones
     */
    public void mostrarHashMap(HashMap<String, Integer> hm){
        for(String genero: hm.keySet()){
            System.out.println(genero + ": " + hm.get(genero));
        }
    }

    /**
     * Muestra los elementos de un HashSet.
     * Se utiliza para mostrar géneros o cantantes.
     *
     * @param hs conjunto de elementos
     */
    public void mostrarHashSet(HashSet<String> hs){
        System.out.println("\nLista de géneros: ");

        for(String elemento : hs){
            System.out.println(elemento);
        }
    }

    /**
     * Permite leer una cadena desde teclado solicitando un dato específico.
     *
     * @param cadena descripción del dato que se desea leer
     * @return cadena introducida por el usuario
     */
    public String leeCadena(String cadena){
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el " + cadena);

        String cadena2 = sc.nextLine();

        return cadena2;
    }

    /**
     * Muestra cuántos cantantes tienen melodías en el catálogo
     * y cuáles son.
     *
     * @param hs conjunto con los nombres de los cantantes
     */
    public void mostrarCuantosYCualesCantantesTienenCancion(HashSet hs){
        System.out.println("Hay " + hs.size() + " cantantes con melodías, y son los siguientes\n");
        System.out.println(hs);
    }

    /**
     * Muestra todas las canciones pertenecientes a un género específico.
     *
     * @param canciones lista de canciones encontradas
     * @param genero género buscado
     */
    public void mostrarCancionesUnGenero(ArrayList<Melodia> canciones, String genero){
        System.out.println("Todas las canciones del genero: " + genero);

        if(canciones.isEmpty()){
            System.out.println("No hay canciones de este género.");
            return;
        }

        for (int i = 0; i < canciones.size(); i++){
            System.out.println(canciones.get(i));
        }
    }

    /**
     * Muestra el valor total del catálogo de melodías.
     *
     * @param total valor total calculado
     */
    public void mostrarValorDeColeccion(float total){
        System.out.println("\nEl valor total de la colección es: $" + total);
    }

    /**
     * Muestra la información de una melodía específica.
     *
     * @param m melodía encontrada
     */
    public void mostrarMelodia(Melodia m){
        if(m != null){
            System.out.println(m);
        }else{
            System.out.println("La melodía no existe");
        }
    }

    /**
     * Solicita al usuario el nombre de una melodía.
     *
     * @return nombre introducido
     */
    public String pedirNombreMelodia(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el nombre de la melodía:");

        return sc.nextLine();
    }

    /**
     * Muestra todas las melodías de un artista.
     *
     * @param canciones lista de canciones del artista
     * @param artista nombre del artista
     */
    public void mostrarMelodiasArtista(ArrayList<Melodia> canciones, String artista){
        System.out.println("\nMelodías del artista: " + artista);

        for(Melodia m : canciones){
            System.out.println(m);
        }
    }

    /**
     * Pregunta al usuario qué dato de la melodía desea modificar.
     *
     * @return nombre del dato a modificar
     */
    public String pedirDatoACorregir(){
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Qué dato deseas corregir?");

        return sc.nextLine();
    }

    /**
     * Solicita al usuario el nuevo valor del dato a modificar.
     *
     * @return nuevo valor introducido
     */
    public String pedirNuevoDato(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el nuevo dato:");

        return sc.nextLine();
    }
}


