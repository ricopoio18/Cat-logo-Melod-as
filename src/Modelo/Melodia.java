package Modelo;

import java.util.Objects;

/**
 * Clase que representa una melodía dentro del catálogo.
 * Contiene información básica como nombre, compositor,
 * año de publicación, género musical, cantante, precio y formato.
 *
 * Esta clase forma parte del modelo en la arquitectura MVC.
 */
public class Melodia {

    // Atributos de la melodía
    private String nombre;
    private String compositor;
    private int año;
    private String generoMusical;
    private String cantante;
    private float precio;
    private String formato;

    /**
     * Constructor por defecto.
     * Inicializa una melodía con valores predeterminados.
     */
    public Melodia() {
        nombre = "But not for me";
        compositor = "Ira Gershwin";
        año = 1994;
        generoMusical = "Jazz";
        cantante = "Ella Fitzgerald";
        precio = 200;
        formato = ".mp3";
    }

    /**
     * Constructor con parámetros para crear una melodía con datos específicos.
     *
     * @param nombre Nombre de la melodía
     * @param compositor Nombre del compositor
     * @param año Año de publicación
     * @param generoMusical Género musical de la melodía
     * @param cantante Cantante que interpreta la melodía
     * @param precio Precio de la melodía
     * @param formato Formato del archivo (ejemplo: .mp3, .wav)
     */
    public Melodia(String nombre, String compositor, int año, String generoMusical, String cantante, float precio, String formato) {
        this.nombre = nombre;
        this.compositor = compositor;
        this.año = año;
        this.generoMusical = generoMusical;
        this.cantante = cantante;
        this.precio = precio;
        this.formato = formato;
    }

    /**
     * Método que compara dos melodías para saber si son iguales.
     * Se consideran iguales si tienen el mismo nombre,
     * compositor y año de publicación.
     *
     * @param obj Objeto a comparar
     * @return true si son iguales, false en caso contrario
     */
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null){
            return false;
        }
        if (getClass() != obj.getClass()){
            return false;
        }

        final Melodia other = (Melodia) obj;

        if (this.año != other.año){
            return false;
        }

        if (!Objects.equals(this.nombre, other.nombre)){
            return false;
        }

        return Objects.equals(this.compositor, other.compositor);
    }

    /**
     * Obtiene el nombre de la melodía.
     *
     * @return nombre de la melodía
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre de la melodía.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el compositor de la melodía.
     *
     * @return nombre del compositor
     */
    public String getCompositor() {
        return compositor;
    }

    /**
     * Modifica el compositor de la melodía.
     *
     * @param compositor nuevo compositor
     */
    public void setCompositor(String compositor){
        this.compositor = compositor;
    }

    /**
     * Obtiene el año de publicación.
     *
     * @return año de la melodía
     */
    public int getAño(){
        return año;
    }

    /**
     * Modifica el año de publicación.
     *
     * @param año nuevo año
     */
    public void setAño(int año){
        this.año = año;
    }

    /**
     * Obtiene el género musical.
     *
     * @return género musical
     */
    public String getGeneroMusical(){
        return generoMusical;
    }

    /**
     * Modifica el género musical.
     *
     * @param generoMusical nuevo género
     */
    public void setGeneroMusical(String generoMusical){
        this.generoMusical = generoMusical;
    }

    /**
     * Obtiene el cantante de la melodía.
     *
     * @return nombre del cantante
     */
    public String getCantante(){
        return cantante;
    }

    /**
     * Modifica el cantante de la melodía.
     *
     * @param cantante nuevo cantante
     */
    public void setCantante(String cantante){
        this.cantante = cantante;
    }

    /**
     * Obtiene el precio de la melodía.
     *
     * @return precio de la melodía
     */
    public float getPrecio(){
        return precio;
    }

    /**
     * Modifica el precio de la melodía.
     *
     * @param precio nuevo precio
     */
    public void setPrecio(float precio){
        this.precio = precio;
    }

    /**
     * Obtiene el formato del archivo de la melodía.
     *
     * @return formato del archivo
     */
    public String getFormato(){
        return formato;
    }

    /**
     * Modifica el formato de la melodía.
     *
     * @param formato nuevo formato
     */
    public void setFormato(String formato){
        this.formato = formato;
    }

    /**
     * Regresa una representación en texto de la melodía.
     * Se usa para mostrar la información en pantalla.
     *
     * @return cadena con la información de la melodía
     */
    @Override
    public String toString(){
        return "\nNombre: "+nombre+
                " \nCompositor: "+ compositor +
                " \nCantante: " + cantante +
                " \nGénero musical: " + generoMusical +
                " \nAño: " + año +
                " \nPrecio: " + precio +
                " \nFormato: " + formato;
    }
}
