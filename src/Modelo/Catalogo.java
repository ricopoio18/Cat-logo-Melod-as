package Modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Clase que representa el catálogo de melodías.
 *
 * Forma parte del Modelo dentro del patrón MVC y se encarga de:
 * - Almacenar todas las melodías
 * - Realizar búsquedas
 * - Agregar o eliminar melodías
 * - Calcular estadísticas sobre la colección
 */
public class Catalogo {

    // Lista donde se almacenan todas las melodías del catálogo
    private ArrayList<Melodia> melodias;

    /**
     * Constructor del catálogo.
     * Inicializa la lista de melodías.
     */
    public Catalogo() {
        melodias = new ArrayList<>();
    }

    /**
     * Agrega una nueva melodía al catálogo si no existe previamente.
     *
     * @param melodia melodía que se desea agregar
     * @return true si la melodía se agregó, false si ya existía
     */
    public boolean agregarMelodia(Melodia melodia) {
        for(Melodia m : melodias){
            if(m.equals(melodia)){
                return false;
            }
        }

        melodias.add(melodia);
        return true;
    }

    /**
     * Elimina una melodía del catálogo buscando por su nombre.
     *
     * @param nombre nombre de la melodía a eliminar
     */
    public void eliminarMelodiaPorNombre(String nombre) {

        for(int i = 0; i < melodias.size(); i++){

            if(melodias.get(i).getNombre().equals(nombre)){

                melodias.remove(i);
                break;
            }
        }
    }

    /**
     * Busca una melodía en el catálogo por su nombre.
     *
     * @param nombre nombre de la melodía
     * @return objeto Melodia encontrado o null si no existe
     */
    public Melodia mostrarInformaciónMelodiaPorNombre(String nombre){

        Melodia m = null;

        for(int i = 0; i < melodias.size(); i++){

            if(melodias.get(i).getNombre().equals(nombre)){

                m = melodias.get(i);
            }

        }

        return m;
    }

    /**
     * Genera una cadena con toda la información
     * de las melodías almacenadas en el catálogo.
     *
     * @return cadena con todas las melodías
     */
    public String mostrarColeccion(){

        String cadena = " ";

        for (Melodia m : melodias){

            cadena += m + "\n";
        }

        return cadena;
    }

    /**
     * Calcula cuántas melodías existen por cada género musical.
     *
     * @return HashMap donde:
     * clave = género musical
     * valor = número de melodías de ese género
     */
    public HashMap<String, Integer> cantidadGeneroMelodias(){

        HashMap<String, Integer> mapa = new HashMap<>();

        for(Melodia melodia: melodias){

            if (!mapa.containsKey(melodia.getGeneroMusical())){

                mapa.put(melodia.getGeneroMusical(), 1);

            }else {

                int valor = mapa.get(melodia.getGeneroMusical());

                valor++;

                mapa.put(melodia.getGeneroMusical(), valor);
            }
        }

        return mapa;
    }

    /**
     * Obtiene todos los géneros musicales presentes
     * en el catálogo de melodías.
     *
     * @return conjunto con los géneros existentes
     */
    public HashSet<String> recuperarTodosLosGeneros(){

        HashSet<String> hs = new HashSet<>();

        for (Melodia melodia: melodias){

            hs.add(melodia.getGeneroMusical());
        }

        return hs;
    }

    /**
     * Calcula el valor total de todas las melodías del catálogo.
     *
     * @return suma total de los precios
     */
    public float valorColeccion(){

        float total = 0;

        for(Melodia melodia: melodias){

            total += melodia.getPrecio();
        }

        return total;
    }

    /**
     * Obtiene todos los cantantes que tienen melodías en el catálogo.
     *
     * @return conjunto con los nombres de los cantantes
     */
    public HashSet<String> cuantosYCualesCantantesTienenMelodias(){

        HashSet<String> hs = new HashSet<>();

        for (Melodia melodia : melodias){

            hs.add(melodia.getCantante());
        }

        return hs;
    }

    /**
     * Obtiene todas las melodías de un género específico.
     *
     * @param genero género musical a buscar
     * @return lista de melodías pertenecientes a ese género
     */
    public ArrayList <Melodia> obtenerMelodiasUnGenero(String genero){

        ArrayList<Melodia> canciones = new ArrayList<>();

        for (Melodia melodia: melodias){

            if(genero.equalsIgnoreCase(melodia.getGeneroMusical())){

                canciones.add(melodia);
            }
        }

        return canciones;
    }

    /**
     * Obtiene todas las melodías de un artista específico.
     * Se considera artista si es cantante o compositor.
     *
     * @param nombre nombre del artista
     * @return lista de melodías del artista
     */
    public ArrayList<Melodia> obtenerMelodiasUnArtista(String nombre){

        ArrayList<Melodia> canciones = new ArrayList<>();

        for (Melodia melodia: melodias){

            if(nombre.equalsIgnoreCase(melodia.getCantante())
                    || nombre.equalsIgnoreCase(melodia.getCompositor()) ){

                canciones.add(melodia);
            }
        }

        return canciones;
    }

    /**
     * Permite modificar algún dato de una melodía existente.
     * El dato se identifica por su nombre.
     *
     * @param nombre nombre de la melodía
     * @param nombreDelDato campo que se desea modificar
     * @param nuevoDato nuevo valor del campo
     */
    public void corregirDatosdeMelodia(String nombre, String nombreDelDato, String nuevoDato){

        for(int i = 0; i < melodias.size(); i++){

            if(melodias.get(i).getNombre().equals(nombre)){

                switch (nombreDelDato){

                    case "nombre":
                        melodias.get(i).setNombre(nuevoDato);
                        break;

                    case "compositor":
                        melodias.get(i).setCompositor(nuevoDato);
                        break;

                    case "año":
                        // Convierte el String recibido a entero
                        int año = Integer.parseInt(nuevoDato);
                        melodias.get(i).setAño(año);
                        break;

                    case "género musical":
                        melodias.get(i).setGeneroMusical(nuevoDato);
                        break;

                    case "cantante":
                        melodias.get(i).setCantante(nuevoDato);
                        break;

                    case "precio":
                        // Convierte el String recibido a float
                        float precio = Float.parseFloat(nuevoDato);
                        melodias.get(i).setPrecio(precio);
                        break;

                    case "formato":
                        melodias.get(i).setFormato(nuevoDato);
                        break;

                    default:
                        System.out.println("Ese datos no existe");
                        break;
                }

                break;
            }
        }
    }
}


